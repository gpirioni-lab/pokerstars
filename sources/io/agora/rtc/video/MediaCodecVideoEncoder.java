package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.graphics.Matrix;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Range;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.EglBase10;
import io.agora.rtc.gl.EglBase14;
import io.agora.rtc.gl.GlRectDrawer;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import javax.microedition.khronos.egl.EGLContext;

@TargetApi(19)
public class MediaCodecVideoEncoder extends MediaCodecBase {
    private static final String[] ASYNC_EXCLUDED_MODELS = {"SM-G7810"};
    private static final int BASE_FRAME_RATE_FOR_AMLOGIC = 30;
    private static final int BASE_FRAME_RATE_FOR_EXYNOS = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_HISI = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_K3 = 30;
    private static final int BASE_FRAME_RATE_FOR_HIS_TOPAZ = 30;
    private static final int BASE_FRAME_RATE_FOR_MTK = 30;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int DEQUEUE_TIMEOUT = 0;
    private static final String[] H264_HW_EXCEPTION_MODELS = {"SAMSUNG-SGH-I337", "Nexus 7", "Nexus 4", "P6-C00", "HM 2A", "XT105", "XT109", "XT1060"};
    private static final String[] H264_HW_QCOM_EXCEPTION_MODELS = {"mi note lte", "redmi note 4x", "1605-a01", "aosp on hammerhead", "lm-x210", "oppo r9s"};
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String[] H265_HW_EXCEPTION_HARDWARES = {"mt6771", "mt6762"};
    private static final String[] H265_HW_EXCEPTION_MODELS = new String[0];
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final String[] INTERVAL_HW_EXCEPTION_MODELS = {"vivo X21A", "MI 8", "MI 6"};
    private static final int INT_INTERVAL_UPPER_LIMIT = 100;
    private static final int INT_SETTING_INTERVAL_VALUE = 10;
    private static final int KBPS_TO_BPS_FACTOR = 900;
    private static final int KBPS_TO_BPS_FACTOR_QCOM = 950;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 3000;
    private static final String[] MTK_NO_ADJUSTMENT_MODELS = {"vivo y83a", "vivo x21i", "vivo X21i A"};
    /* access modifiers changed from: private */
    public static final String TAG = "MediaCodecVideoEncoder";
    private static final boolean VERBOSE = false;
    private static final int VIDEO_ControlRateConstant = 2;
    private static final int VIDEO_ControlRateVariable = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static String codecOmxName = null;
    private static MediaCodecVideoEncoderErrorCallback errorCallback;
    private static Set<String> hwEncoderDisabledTypes = new HashSet();
    private static int mH264SupportProfileHigh = 0;
    private static final int[] supportedColorList = {19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk.", "OMX.MS."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.IMG.TOPAZ.", "OMX.hisi.", "OMX.k3.", "OMX.amlogic.", "OMX.rk."};
    private static final int[] supportedSurfaceColorList = {2130708361};
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom."};
    private int SDKVer;
    /* access modifiers changed from: private */
    public MediaCodecEncoderCallback asyncEncoderCallback;
    /* access modifiers changed from: private */
    public final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();
    private int bitrateAdjustmentType;
    private int bitrateMode = 2;
    /* access modifiers changed from: private */
    public final Object callbackLock = new Object();
    private ChipProperties chipProperties = null;
    private String codecName;
    private int colorFormat;
    /* access modifiers changed from: private */
    public ByteBuffer configData = null;
    private int converted_bps;
    private String cpuModel;
    private Handler dedicatedHandler = null;
    private HandlerThread dedicatedHandlerThread;
    private String deviceModel;
    private GlRectDrawer drawer;
    private boolean eglAttachedOnDedicatedThread = false;
    private EglBase eglBase;
    private FileOutputStream fos = null;
    private boolean hasPendingKeyFrame = false;
    private int height;
    private int heightAlignment = 4;
    private Surface inputSurface;
    private boolean isInitialized = false;
    private int keyFrameEncodeMinInterval = 100;
    private int keyFrameIntervalInMsec = 0;
    private long lastKeyFrameTimeMs = 0;
    private long lastResetForQcomTimeMs = 0;
    private int lastSetFps;
    private int maxSupportedBitrate = 0;
    private int maxSupportedHeight = 32768;
    private int maxSupportedWidth = 32768;
    /* access modifiers changed from: private */
    public MediaCodec mediaCodec;
    private int memoryType = 0;
    private int minSupportedBitrate = 0;
    private int minSupportedHeight = 2;
    private int minSupportedWidth = 2;
    /* access modifiers changed from: private */
    public long nativeHandle;
    @Deprecated
    private ByteBuffer[] outputBuffers;
    private int outputFrameRotation;
    private int profile = 66;
    private boolean qcomExceptionModel = false;
    private final Matrix rotateMatrix = new Matrix();
    private String settingAdjustmentConfs = null;
    private int settingAdjustmentReset = -1;
    private int settingBitrateAdjustmentType = -1;
    private int settingBitrateBaseFPS = -1;
    private int settingBitrateFactor = -1;
    private int settingBitrateMode = -1;
    private int settingCodecParameterForExynos = -1;
    private int settingHighProfile = -1;
    private String settingInitConfs = null;
    private int settingMaxFPS = -1;
    private int settingMaxHeight = -1;
    private int settingMaxWidth = -1;
    private int supportCodecs = 0;
    private VideoCodecType type;
    /* access modifiers changed from: private */
    public boolean useAsyncMode = false;
    private int width;
    private int widthAlignment = 16;

    public enum BitrateAdjustmentType {
        NO_ADJUSTMENT,
        FRAMERATE_ADJUSTMENT,
        ACTUAL_FRAMERATE_ADJUSTMENT,
        DYNAMIC_ADJUSTMENT
    }

    private static class ChipProperties {
        public int baseFrameRate;
        public BitrateAdjustmentType bitrateAdjustmentType;
        public String chipName;
        public int highProfileMinSdkVersion;
        public int initFrameRate;
        public boolean isNeedResetWhenDownBps;

        ChipProperties(String str, BitrateAdjustmentType bitrateAdjustmentType2, boolean z10, int i10, int i11, int i12) {
            this.chipName = str;
            this.bitrateAdjustmentType = bitrateAdjustmentType2;
            this.isNeedResetWhenDownBps = z10;
            this.baseFrameRate = i10;
            this.initFrameRate = i11;
            this.highProfileMinSdkVersion = i12;
        }
    }

    private static class EncoderProperties {
        public final String codecName;
        public final int colorFormat;
        public final boolean supportedList;

        public EncoderProperties(String str, int i10, boolean z10) {
            this.codecName = str;
            this.colorFormat = i10;
            this.supportedList = z10;
        }
    }

    public static class InitParameters {
        int bitrateKbps;
        int codec;
        String customConfigJson;
        boolean fallbackToBaselineProfile;
        int fps;
        int height;
        int init_fps;
        int keyInterval;
        int profile;
        EGLContext sharedEgl10Context;
        android.opengl.EGLContext sharedEgl14Context;
        boolean useAsyncMode;
        boolean useSurface;
        int width;

        public InitParameters(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, boolean z10, boolean z11, boolean z12, android.opengl.EGLContext eGLContext, EGLContext eGLContext2, String str) {
            this.codec = i10;
            this.width = i11;
            this.height = i12;
            this.bitrateKbps = i13;
            this.fps = i14;
            this.init_fps = i15;
            this.keyInterval = i16;
            this.fallbackToBaselineProfile = z10;
            this.profile = i17;
            this.useAsyncMode = z11;
            this.useSurface = z12;
            this.sharedEgl14Context = eGLContext;
            this.sharedEgl10Context = eGLContext2;
            if (!TextUtils.isEmpty(str)) {
                this.customConfigJson = new String(Base64.decode(str, 0));
            }
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(VideoCodecType.values()[this.codec]);
            sb2.append(" : " + this.width + " x " + this.height);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(" @ ");
            sb3.append(this.bitrateKbps);
            sb3.append(" Kbps,");
            sb2.append(sb3.toString());
            sb2.append(" Fps: ");
            sb2.append(this.fps + ",");
            sb2.append(" Key interval: " + this.keyInterval + "s,");
            sb2.append(" Encode from texture : " + this.useSurface + ",");
            sb2.append(" Async mode: " + this.useAsyncMode + ".");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(" Shared ctx: ");
            Object obj = this.sharedEgl14Context;
            if (obj == null) {
                obj = this.sharedEgl10Context;
            }
            sb4.append(obj);
            sb4.append(".");
            sb2.append(sb4.toString());
            sb2.append(" Custom config: " + this.customConfigJson);
            return sb2.toString();
        }
    }

    static class InputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;

        public InputBufferInfo(int i10, ByteBuffer byteBuffer) {
            this.index = i10;
            this.buffer = byteBuffer;
        }
    }

    @TargetApi(21)
    private class MediaCodecEncoderCallback extends MediaCodec.Callback {
        boolean stale;

        private MediaCodecEncoderCallback() {
            this.stale = false;
        }

        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            String access$100 = MediaCodecVideoEncoder.TAG;
            Logging.e(access$100, "onError " + codecException);
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
            mediaCodecVideoEncoder.verboseLog("onInputBufferAvailable " + i10);
            synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                if (this.stale) {
                    Logging.w(MediaCodecVideoEncoder.TAG, "discard stale available input buffer");
                } else {
                    MediaCodecVideoEncoder.this.availableInputIndexes.add(Integer.valueOf(i10));
                }
            }
        }

        public void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
            boolean z10;
            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
            mediaCodecVideoEncoder.verboseLog("onOutputBufferAvailable: " + i10);
            synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                if (this.stale) {
                    Logging.w(MediaCodecVideoEncoder.TAG, "discard stale available output buffer");
                    return;
                }
                try {
                    ByteBuffer outputBuffer = MediaCodecVideoEncoder.this.mediaCodec.getOutputBuffer(i10);
                    if (outputBuffer == null) {
                        String access$100 = MediaCodecVideoEncoder.TAG;
                        Logging.e(access$100, "failed to get output buffer, index: " + i10);
                        return;
                    }
                    try {
                        if ((bufferInfo.flags & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            String access$1002 = MediaCodecVideoEncoder.TAG;
                            Logging.d(access$1002, "[async] Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                            ByteBuffer unused = MediaCodecVideoEncoder.this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                            MediaCodecVideoEncoder.this.configData.put(outputBuffer);
                        } else {
                            OutputBufferInfo access$1100 = MediaCodecVideoEncoder.this.createOutputBufferInfo(bufferInfo, i10, outputBuffer);
                            MediaCodecVideoEncoder mediaCodecVideoEncoder2 = MediaCodecVideoEncoder.this;
                            mediaCodecVideoEncoder2.onAsyncEncodeFrameResult(mediaCodecVideoEncoder2.nativeHandle, true, access$1100);
                        }
                    } catch (Exception e10) {
                        Logging.e(MediaCodecVideoEncoder.TAG, "handle output buffer error", e10);
                    }
                    MediaCodecVideoEncoder mediaCodecVideoEncoder3 = MediaCodecVideoEncoder.this;
                    mediaCodecVideoEncoder3.verboseLog("releaseOutputBuffer: " + i10);
                    MediaCodecVideoEncoder.this.mediaCodec.releaseOutputBuffer(i10, false);
                } catch (IllegalStateException e11) {
                    String access$1003 = MediaCodecVideoEncoder.TAG;
                    Logging.e(access$1003, "getOutputBuffer exception, index: " + i10, e11);
                }
            }
        }

        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            String access$100 = MediaCodecVideoEncoder.TAG;
            Logging.w(access$100, "onOutputFormatChanged " + mediaFormat);
        }
    }

    public interface MediaCodecVideoEncoderErrorCallback {
        void onMediaCodecVideoEncoderCriticalError(int i10);
    }

    static class OutputBufferInfo {
        public final ByteBuffer buffer;
        public final int index;
        public final boolean isKeyFrame;
        public final long presentationTimestampUs;
        public final int size;

        public OutputBufferInfo(int i10, ByteBuffer byteBuffer, boolean z10, long j10, int i11) {
            this.index = i10;
            this.buffer = byteBuffer;
            this.isKeyFrame = z10;
            this.presentationTimestampUs = j10;
            this.size = i11;
        }
    }

    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    private static boolean checkMinSDKVersion(String str, boolean z10) {
        if (z10 || str.startsWith("OMX.qcom.") || str.startsWith("OMX.MTK.") || str.startsWith("OMX.Exynos.") || str.startsWith("OMX.IMG.TOPAZ.")) {
            return true;
        }
        str.startsWith("OMX.k3.");
        return true;
    }

    private int convertBitRate(int i10, int i11) {
        ChipProperties chipProperties2 = this.chipProperties;
        if (chipProperties2.bitrateAdjustmentType == BitrateAdjustmentType.FRAMERATE_ADJUSTMENT) {
            i10 = (i10 * chipProperties2.baseFrameRate) / i11;
        }
        int i12 = this.settingBitrateFactor;
        if (i12 <= 0) {
            if (chipProperties2.chipName.startsWith("OMX.rk.") || this.type == VideoCodecType.VIDEO_CODEC_H265) {
                i12 = 1000;
            } else if (this.chipProperties.chipName.startsWith("OMX.qcom.")) {
                i12 = KBPS_TO_BPS_FACTOR_QCOM;
            } else {
                i12 = KBPS_TO_BPS_FACTOR;
            }
        }
        return i12 * i10;
    }

    static MediaCodec createByCodecName(String str) {
        try {
            return MediaCodec.createByCodecName(str);
        } catch (Exception e10) {
            Logging.e(TAG, "create media encoder failed, ", e10);
            return null;
        }
    }

    @SuppressLint({"NewApi"})
    private boolean createEncoder(InitParameters initParameters) throws RuntimeException {
        EncoderProperties encoderProperties;
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        String str = TAG;
        Logging.i(str, "Java initEncode: " + initParameters.toString());
        int i10 = initParameters.width;
        this.width = i10;
        int i11 = initParameters.height;
        this.height = i11;
        if (i10 < this.minSupportedWidth || i11 < this.minSupportedHeight) {
            Logging.w(str, "Not supported size:" + this.width + "x" + this.height);
            return false;
        }
        if (initParameters.fps < 1) {
            initParameters.fps = 1;
        }
        if (initParameters.keyInterval < 1) {
            initParameters.keyInterval = 1;
        }
        this.lastSetFps = initParameters.fps;
        this.keyFrameIntervalInMsec = initParameters.keyInterval * 1000;
        this.lastKeyFrameTimeMs = 0;
        this.lastResetForQcomTimeMs = SystemClock.elapsedRealtime();
        VideoCodecType videoCodecType = VideoCodecType.values()[initParameters.codec];
        this.type = videoCodecType;
        String str2 = "video/hevc";
        if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
            String[] strArr = supportedVp8HwCodecPrefixes;
            if (initParameters.useSurface) {
                iArr4 = supportedSurfaceColorList;
            } else {
                iArr4 = supportedColorList;
            }
            encoderProperties = findHwEncoder("video/x-vnd.on2.vp8", strArr, iArr4);
            str2 = "video/x-vnd.on2.vp8";
        } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
            String[] strArr2 = supportedH264HwCodecPrefixes;
            if (initParameters.useSurface) {
                iArr3 = supportedSurfaceColorList;
            } else {
                iArr3 = supportedColorList;
            }
            encoderProperties = findHwEncoder("video/x-vnd.on2.vp9", strArr2, iArr3);
            str2 = "video/x-vnd.on2.vp9";
        } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
            String[] strArr3 = supportedH264HwCodecPrefixes;
            if (initParameters.useSurface) {
                iArr2 = supportedSurfaceColorList;
            } else {
                iArr2 = supportedColorList;
            }
            encoderProperties = findHwEncoder("video/avc", strArr3, iArr2);
            str2 = "video/avc";
        } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
            String[] strArr4 = supportedH265HwCodecPrefixes;
            if (initParameters.useSurface) {
                iArr = supportedSurfaceColorList;
            } else {
                iArr = supportedColorList;
            }
            encoderProperties = findHwEncoder(str2, strArr4, iArr);
        } else {
            encoderProperties = null;
            str2 = null;
        }
        if (encoderProperties != null) {
            ChipProperties chipProperties2 = getChipProperties(encoderProperties.codecName, initParameters.fps);
            this.chipProperties = chipProperties2;
            if (this.settingBitrateAdjustmentType > 0) {
                chipProperties2.bitrateAdjustmentType = BitrateAdjustmentType.values()[this.settingBitrateAdjustmentType];
            }
            int i12 = this.settingBitrateBaseFPS;
            if (i12 > 0) {
                ChipProperties chipProperties3 = this.chipProperties;
                chipProperties3.baseFrameRate = i12;
                chipProperties3.initFrameRate = i12;
            }
            this.converted_bps = convertBitRate(initParameters.bitrateKbps, initParameters.fps);
            MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str2, this.width, this.height);
            if ((this.settingHighProfile > 0 || Build.VERSION.SDK_INT >= this.chipProperties.highProfileMinSdkVersion) && initParameters.profile == 100) {
                Logging.i(str, "Set high profile and level");
                VideoCodecType videoCodecType2 = this.type;
                if (videoCodecType2 == VideoCodecType.VIDEO_CODEC_H264) {
                    createVideoFormat.setInteger(Scopes.PROFILE, 8);
                    createVideoFormat.setInteger(FirebaseAnalytics.Param.LEVEL, 512);
                } else if (videoCodecType2 == VideoCodecType.VIDEO_CODEC_H265) {
                    createVideoFormat.setInteger(Scopes.PROFILE, 1);
                    createVideoFormat.setInteger(FirebaseAnalytics.Param.LEVEL, 256);
                }
                this.profile = 100;
            } else {
                this.profile = 66;
            }
            createVideoFormat.setInteger("bitrate", this.converted_bps);
            int i13 = this.settingBitrateMode;
            if (i13 > 0) {
                this.bitrateMode = i13;
            } else if (encoderProperties.codecName.startsWith("OMX.rk.") || this.type == VideoCodecType.VIDEO_CODEC_H265) {
                this.bitrateMode = 2;
            } else if (!this.qcomExceptionModel) {
                this.bitrateMode = 1;
            }
            createVideoFormat.setInteger("bitrate-mode", this.bitrateMode);
            createVideoFormat.setInteger("color-format", encoderProperties.colorFormat);
            ChipProperties chipProperties4 = this.chipProperties;
            if (chipProperties4.bitrateAdjustmentType == BitrateAdjustmentType.NO_ADJUSTMENT) {
                createVideoFormat.setInteger("frame-rate", initParameters.init_fps);
            } else {
                createVideoFormat.setInteger("frame-rate", chipProperties4.initFrameRate);
            }
            List asList = Arrays.asList(INTERVAL_HW_EXCEPTION_MODELS);
            String str3 = Build.MODEL;
            if (asList.contains(str3) && initParameters.keyInterval >= 100) {
                Logging.i(str, "keyInterval: " + initParameters.keyInterval);
                Logging.i(str, "Model: " + str3 + " ,need to modify interval.");
                initParameters.keyInterval = 10;
            }
            if (this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval);
            } else {
                createVideoFormat.setInteger("i-frame-interval", initParameters.keyInterval + 1);
            }
            if (!TextUtils.isEmpty(initParameters.customConfigJson)) {
                applyCustomConfig(createVideoFormat, initParameters.customConfigJson);
            }
            Logging.d(str, "Format: " + createVideoFormat);
            MediaCodec createByCodecName = createByCodecName(encoderProperties.codecName);
            this.mediaCodec = createByCodecName;
            if (createByCodecName != null) {
                if (this.useAsyncMode) {
                    MediaCodecEncoderCallback mediaCodecEncoderCallback = new MediaCodecEncoderCallback();
                    this.asyncEncoderCallback = mediaCodecEncoderCallback;
                    this.mediaCodec.setCallback(mediaCodecEncoderCallback, this.dedicatedHandler);
                }
                this.mediaCodec.configure(createVideoFormat, (Surface) null, (MediaCrypto) null, 1);
                this.codecName = encoderProperties.codecName;
                Logging.i(str, "codecName: " + this.codecName);
                this.colorFormat = encoderProperties.colorFormat;
                if (initParameters.useSurface) {
                    this.memoryType = 11;
                } else {
                    this.memoryType = 0;
                }
                this.bitrateAdjustmentType = this.chipProperties.bitrateAdjustmentType.ordinal();
                return true;
            }
            throw new RuntimeException("Can not create media encoder");
        }
        throw new RuntimeException("Can not find HW encoder for " + this.type);
    }

    /* access modifiers changed from: private */
    public OutputBufferInfo createOutputBufferInfo(MediaCodec.BufferInfo bufferInfo, int i10, ByteBuffer byteBuffer) {
        boolean z10;
        VideoCodecType videoCodecType;
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        if ((bufferInfo.flags & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            Logging.d(TAG, "Sync frame generated");
        }
        if (!z10 || !((videoCodecType = this.type) == VideoCodecType.VIDEO_CODEC_H264 || videoCodecType == VideoCodecType.VIDEO_CODEC_H265)) {
            return new OutputBufferInfo(i10, byteBuffer.slice(), z10, bufferInfo.presentationTimeUs, bufferInfo.size);
        }
        String str = TAG;
        Logging.d(str, "Appending config frame of size " + this.configData.capacity() + " to output buffer with offset " + bufferInfo.offset + ", size " + bufferInfo.size);
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(this.configData.capacity() + bufferInfo.size);
        this.configData.rewind();
        allocateDirect.put(this.configData);
        allocateDirect.put(byteBuffer);
        allocateDirect.position(0);
        return new OutputBufferInfo(i10, allocateDirect, z10, bufferInfo.presentationTimeUs, bufferInfo.size + this.configData.capacity());
    }

    public static void disableH264HwCodec() {
        Logging.w(TAG, "H.264 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.w(TAG, "H.265 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/hevc");
    }

    public static void disableVp8HwCodec() {
        Logging.w(TAG, "VP8 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.w(TAG, "VP9 encoding is disabled by application.");
        hwEncoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    /* access modifiers changed from: private */
    public boolean doInitEncoder(InitParameters initParameters) {
        if (this.isInitialized) {
            Logging.w(TAG, "already initialized!");
            return true;
        }
        try {
            if (!createEncoder(initParameters)) {
                Logging.e(TAG, "failed to create hardware encoder!!");
                return false;
            }
            this.isInitialized = true;
            initEglForEncoderIfNeeded(initParameters);
            this.mediaCodec.start();
            if (!this.useAsyncMode) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                String str = TAG;
                Logging.d(str, "Output buffers: " + this.outputBuffers.length);
            }
            return true;
        } catch (Exception e10) {
            Logging.e(TAG, "failed to create hardware encoder,", e10);
            try {
                release();
            } catch (Exception e11) {
                Logging.e(TAG, "failed to release hardware encoder,", e11);
            }
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void doReleaseEncoder() {
        if (!this.isInitialized) {
            Logging.e(TAG, "doReleaseEncoder: encoder is not initialized!");
            return;
        }
        boolean z10 = false;
        this.isInitialized = false;
        releaseEglForEncoderIfNeeded();
        final AnonymousClass1CaughtException r12 = new Object() {

            /* renamed from: e  reason: collision with root package name */
            Exception f38869e;
        };
        final MediaCodec mediaCodec2 = this.mediaCodec;
        if (mediaCodec2 != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            new Thread(new Runnable() {
                public void run() {
                    Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread");
                    try {
                        Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder: MediaCodec.stop");
                        mediaCodec2.stop();
                    } catch (Exception e10) {
                        Logging.e(MediaCodecVideoEncoder.TAG, "Media encoder stop failed", e10);
                    }
                    try {
                        Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder: MediaCodec.release");
                        mediaCodec2.release();
                    } catch (Exception e11) {
                        Logging.e(MediaCodecVideoEncoder.TAG, "Media encoder release failed", e11);
                        r12.f38869e = e11;
                    }
                    Logging.i(MediaCodecVideoEncoder.TAG, "Java releaseEncoder on release thread done");
                    countDownLatch.countDown();
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS)) {
                Logging.e(TAG, "Media encoder release timeout");
                z10 = true;
            }
            this.mediaCodec = null;
        }
        if (z10) {
            codecErrors++;
            if (errorCallback != null) {
                Logging.e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoEncoderCriticalError(codecErrors);
            }
            throw new RuntimeException("Media encoder release timeout.");
        } else if (r12.f38869e == null) {
            Logging.i(TAG, "Java releaseEncoder done");
        } else {
            RuntimeException runtimeException = new RuntimeException(r12.f38869e);
            runtimeException.setStackTrace(ThreadUtils.concatStackTraces(r12.f38869e.getStackTrace(), runtimeException.getStackTrace()));
            throw runtimeException;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v0, resolved type: io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v1, resolved type: io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v4, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v9, resolved type: io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v7, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static io.agora.rtc.video.MediaCodecVideoEncoder.EncoderProperties do_findHwEncoder(java.lang.String r17, java.lang.String[] r18, int[] r19) {
        /*
            r0 = r17
            r1 = r19
            r2 = 0
            r3 = r1[r2]
            r4 = 2130708361(0x7f000789, float:1.701803E38)
            r5 = 1
            if (r3 != r4) goto L_0x000f
            r3 = 1
            goto L_0x0010
        L_0x000f:
            r3 = 0
        L_0x0010:
            java.lang.String r6 = TAG
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Model: "
            r7.append(r8)
            java.lang.String r9 = android.os.Build.MODEL
            r7.append(r9)
            java.lang.String r10 = ", hardware: "
            r7.append(r10)
            java.lang.String r10 = android.os.Build.HARDWARE
            r7.append(r10)
            java.lang.String r7 = r7.toString()
            io.agora.rtc.internal.Logging.i(r6, r7)
            java.lang.String r7 = "video/avc"
            boolean r11 = r0.equals(r7)
            r12 = 0
            if (r11 == 0) goto L_0x006a
            java.lang.String[] r11 = H264_HW_EXCEPTION_MODELS
            java.util.List r11 = java.util.Arrays.asList(r11)
            boolean r11 = r11.contains(r9)
            if (r11 == 0) goto L_0x005f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r8)
            r0.append(r9)
            java.lang.String r1 = " has black listed H.264 encoder."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            io.agora.rtc.internal.Logging.w(r6, r0)
            return r12
        L_0x005f:
            java.lang.String r6 = "kirin970"
            boolean r6 = r10.equalsIgnoreCase(r6)
            if (r6 == 0) goto L_0x0098
            if (r3 != 0) goto L_0x0098
            return r12
        L_0x006a:
            java.lang.String r8 = "video/hevc"
            boolean r8 = r0.equals(r8)
            if (r8 == 0) goto L_0x0098
            java.lang.String[] r8 = H265_HW_EXCEPTION_HARDWARES
            java.util.List r8 = java.util.Arrays.asList(r8)
            boolean r8 = r8.contains(r10)
            if (r8 == 0) goto L_0x0098
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Hardware: "
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = " has black listed H.265 encoder."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            io.agora.rtc.internal.Logging.w(r6, r0)
            return r12
        L_0x0098:
            r6 = 0
        L_0x0099:
            int r8 = android.media.MediaCodecList.getCodecCount()
            if (r6 >= r8) goto L_0x0221
            android.media.MediaCodecInfo r8 = android.media.MediaCodecList.getCodecInfoAt(r6)
            boolean r9 = r8.isEncoder()
            if (r9 != 0) goto L_0x00ad
        L_0x00a9:
            r16 = 1
            goto L_0x0217
        L_0x00ad:
            java.lang.String[] r9 = r8.getSupportedTypes()
            int r10 = r9.length
            r11 = 0
        L_0x00b3:
            if (r11 >= r10) goto L_0x00c5
            r13 = r9[r11]
            boolean r13 = r13.equals(r0)
            if (r13 == 0) goto L_0x00c2
            java.lang.String r9 = r8.getName()
            goto L_0x00c6
        L_0x00c2:
            int r11 = r11 + 1
            goto L_0x00b3
        L_0x00c5:
            r9 = r12
        L_0x00c6:
            if (r9 != 0) goto L_0x00c9
            goto L_0x00a9
        L_0x00c9:
            boolean r10 = checkMinSDKVersion(r9, r3)
            if (r10 != 0) goto L_0x00e6
            java.lang.String r8 = TAG
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "Check min sdk version failed, "
            r10.append(r11)
            r10.append(r9)
            java.lang.String r9 = r10.toString()
            io.agora.rtc.internal.Logging.e(r8, r9)
            goto L_0x00a9
        L_0x00e6:
            java.lang.String r10 = TAG
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = "Found candidate encoder "
            r11.append(r13)
            r11.append(r9)
            java.lang.String r11 = r11.toString()
            io.agora.rtc.internal.Logging.i(r10, r11)
            java.lang.String r10 = "OMX."
            boolean r10 = r9.startsWith(r10)
            if (r10 != 0) goto L_0x0107
            if (r3 != 0) goto L_0x0107
            goto L_0x00a9
        L_0x0107:
            codecOmxName = r9
            android.media.MediaCodecInfo$CodecCapabilities r8 = r8.getCapabilitiesForType(r0)
            boolean r10 = r0.equals(r7)
            if (r10 == 0) goto L_0x0126
            android.media.MediaCodecInfo$CodecProfileLevel[] r10 = r8.profileLevels
            int r11 = r10.length
            r13 = 0
        L_0x0117:
            if (r13 >= r11) goto L_0x0126
            r14 = r10[r13]
            int r14 = r14.profile
            r15 = 8
            if (r14 != r15) goto L_0x0123
            mH264SupportProfileHigh = r5
        L_0x0123:
            int r13 = r13 + 1
            goto L_0x0117
        L_0x0126:
            java.lang.String r10 = "OMX.amlogic."
            boolean r10 = r9.startsWith(r10)
            r11 = 19
            if (r10 == 0) goto L_0x013e
            if (r3 == 0) goto L_0x0138
            io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties r0 = new io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties
            r0.<init>(r9, r4, r5)
            return r0
        L_0x0138:
            io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties r0 = new io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties
            r0.<init>(r9, r11, r5)
            return r0
        L_0x013e:
            int[] r10 = r8.colorFormats
            int r13 = r10.length
            java.lang.String r14 = "   Color:"
            r15 = 0
        L_0x0144:
            r4 = 21
            if (r15 >= r13) goto L_0x016e
            r12 = r10[r15]
            if (r4 != r12) goto L_0x014d
            r2 = 1
        L_0x014d:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r14)
            java.lang.String r14 = " 0x"
            r4.append(r14)
            java.lang.String r12 = java.lang.Integer.toHexString(r12)
            r4.append(r12)
            java.lang.String r12 = ", "
            r4.append(r12)
            java.lang.String r14 = r4.toString()
            int r15 = r15 + 1
            r12 = 0
            goto L_0x0144
        L_0x016e:
            java.lang.String r10 = TAG
            io.agora.rtc.internal.Logging.d(r10, r14)
            int r10 = r1.length
            r12 = 0
        L_0x0175:
            if (r12 >= r10) goto L_0x00a9
            r13 = r1[r12]
            int[] r14 = r8.colorFormats
            int r15 = r14.length
            r4 = 0
        L_0x017d:
            if (r4 >= r15) goto L_0x020c
            r5 = r14[r4]
            if (r5 != r13) goto L_0x0203
            java.lang.String r1 = ". Color: 0x"
            java.lang.String r3 = " : "
            java.lang.String r4 = "Found target encoder for mime "
            if (r5 != r11) goto L_0x01d8
            r6 = 1
            if (r2 != r6) goto L_0x01d8
            java.lang.String r2 = "OMX.IMG.TOPAZ."
            boolean r2 = r9.startsWith(r2)
            if (r2 != 0) goto L_0x01a6
            java.lang.String r2 = "OMX.hisi."
            boolean r2 = r9.startsWith(r2)
            if (r2 != 0) goto L_0x01a6
            java.lang.String r2 = "OMX.k3."
            boolean r2 = r9.startsWith(r2)
            if (r2 == 0) goto L_0x01d8
        L_0x01a6:
            java.lang.String r2 = TAG
            java.lang.String r5 = "TOPAZ,force use COLOR_FormatYUV420SemiPlanar"
            io.agora.rtc.internal.Logging.i(r2, r5)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            r5.append(r0)
            r5.append(r3)
            r5.append(r9)
            r5.append(r1)
            r0 = 21
            java.lang.String r1 = java.lang.Integer.toHexString(r0)
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            io.agora.rtc.internal.Logging.i(r2, r1)
            io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties r1 = new io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties
            r2 = 1
            r1.<init>(r9, r0, r2)
            return r1
        L_0x01d8:
            java.lang.String r2 = TAG
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r0)
            r6.append(r3)
            r6.append(r9)
            r6.append(r1)
            java.lang.String r0 = java.lang.Integer.toHexString(r5)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            io.agora.rtc.internal.Logging.i(r2, r0)
            io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties r0 = new io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties
            r1 = 1
            r0.<init>(r9, r5, r1)
            return r0
        L_0x0203:
            r5 = 21
            r16 = 1
            int r4 = r4 + 1
            r5 = 1
            goto L_0x017d
        L_0x020c:
            r5 = 21
            r16 = 1
            int r12 = r12 + 1
            r4 = 21
            r5 = 1
            goto L_0x0175
        L_0x0217:
            int r6 = r6 + 1
            r2 = 0
            r4 = 2130708361(0x7f000789, float:1.701803E38)
            r5 = 1
            r12 = 0
            goto L_0x0099
        L_0x0221:
            r2 = r12
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.do_findHwEncoder(java.lang.String, java.lang.String[], int[]):io.agora.rtc.video.MediaCodecVideoEncoder$EncoderProperties");
    }

    private static EncoderProperties findHwEncoder(String str, String[] strArr, int[] iArr) {
        try {
            return do_findHwEncoder(str, strArr, iArr);
        } catch (Exception unused) {
            return null;
        }
    }

    private ChipProperties getChipProperties(String str, int i10) {
        if (str.startsWith("OMX.qcom.")) {
            List asList = Arrays.asList(H264_HW_QCOM_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (asList.contains(str2.toLowerCase())) {
                String str3 = TAG;
                Logging.w(str3, "Qcom Exception Model: " + str2);
                this.qcomExceptionModel = true;
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, true, i10, i10, 21);
            }
            this.qcomExceptionModel = false;
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i10, i10, 21);
        } else if (str.startsWith("OMX.MTK.")) {
            String str4 = Build.HARDWARE;
            String str5 = TAG;
            Logging.i(str5, "MTK hardware: " + str4);
            if (str4.equalsIgnoreCase("mt6763") || str4.equalsIgnoreCase("mt6763t")) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i10, i10, 21);
            } else if (Arrays.asList(MTK_NO_ADJUSTMENT_MODELS).contains(Build.MODEL)) {
                return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i10, i10, 21);
            } else if (str4.equalsIgnoreCase("mt6735") || str4.equalsIgnoreCase("mt8167")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, Integer.MAX_VALUE);
            } else {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, 21);
            }
        } else if (str.startsWith("OMX.Exynos.")) {
            String str6 = Build.MODEL;
            if (str6.equalsIgnoreCase("MX4 Pro")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, Integer.MAX_VALUE);
            } else if (Build.MANUFACTURER.equalsIgnoreCase("vivo") && str6.equalsIgnoreCase("V1938CT")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, 21);
            } else if (this.settingCodecParameterForExynos <= 0 || Build.VERSION.SDK_INT <= 28) {
                return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
            } else {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, 21);
            }
        } else if (str.startsWith("OMX.IMG.TOPAZ.")) {
            if (Build.HARDWARE.equalsIgnoreCase("hi6250")) {
                return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, Integer.MAX_VALUE);
            }
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.hisi.")) {
            return new ChipProperties(str, BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT, false, i10, i10, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.k3.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, 21);
        } else if (str.startsWith("OMX.amlogic.")) {
            Logging.i(TAG, "getChipProperties for amlogic");
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else if (str.startsWith("OMX.rk.")) {
            return new ChipProperties(str, BitrateAdjustmentType.FRAMERATE_ADJUSTMENT, false, 30, 30, Integer.MAX_VALUE);
        } else {
            Logging.i(TAG, "getChipProperties from unsupported chip list");
            return new ChipProperties(str, BitrateAdjustmentType.NO_ADJUSTMENT, false, i10, i10, 23);
        }
    }

    private void getEncoderProperties(int i10) {
        String[] strArr = {"video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9", "video/avc", "video/hevc"};
        this.supportCodecs = 0;
        String str = null;
        for (int i11 = 0; i11 < MediaCodecList.getCodecCount(); i11++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i11);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equals("video/x-vnd.on2.vp8")) {
                        this.supportCodecs |= 1;
                    } else if (str2.equals("video/avc")) {
                        this.supportCodecs |= 2;
                    } else if (str2.equals("video/hevc")) {
                        this.supportCodecs |= 4;
                    }
                    if (str == null && str2.equals(strArr[i10])) {
                        str = codecInfoAt.getName();
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strArr[i10]);
                        if (isA50OrHigher()) {
                            MediaCodecInfo.VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                            Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                            Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                            this.maxSupportedWidth = supportedWidths.getUpper().intValue();
                            this.maxSupportedHeight = supportedHeights.getUpper().intValue();
                            this.minSupportedWidth = supportedWidths.getLower().intValue();
                            this.minSupportedHeight = supportedHeights.getLower().intValue();
                            this.widthAlignment = videoCapabilities.getWidthAlignment();
                            this.heightAlignment = videoCapabilities.getHeightAlignment();
                            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
                            this.maxSupportedBitrate = bitrateRange.getUpper().intValue();
                            this.minSupportedBitrate = bitrateRange.getLower().intValue();
                            Logging.i(TAG, "max supported size:" + this.maxSupportedWidth + "x" + this.maxSupportedHeight + " min supported size:" + this.minSupportedWidth + "x" + this.minSupportedHeight + " align size: " + this.widthAlignment + "x" + this.heightAlignment + " bitrate range: " + this.maxSupportedBitrate + " -> " + this.minSupportedBitrate);
                        }
                    }
                }
            }
        }
        this.SDKVer = Build.VERSION.SDK_INT;
        this.deviceModel = Build.MODEL;
        this.cpuModel = Build.HARDWARE;
    }

    public static int getHWEncoderManufactor() {
        if (codecOmxName.startsWith("OMX.qcom.")) {
            return 0;
        }
        if (codecOmxName.startsWith("OMX.MTK.")) {
            return 1;
        }
        if (codecOmxName.startsWith("OMX.Exynos.")) {
            return 2;
        }
        if (codecOmxName.startsWith("OMX.IMG.TOPAZ.")) {
            return 3;
        }
        if (codecOmxName.startsWith("OMX.k3.")) {
            return 4;
        }
        if (codecOmxName.startsWith("OMX.hisi.")) {
            return 5;
        }
        if (codecOmxName.startsWith("OMX.amlogic.")) {
            return 6;
        }
        if (codecOmxName.startsWith("OMX.rk.")) {
            return 7;
        }
        return -1;
    }

    private void initEglForEncoderIfNeeded(InitParameters initParameters) {
        if (initParameters.useSurface) {
            this.eglAttachedOnDedicatedThread = false;
            android.opengl.EGLContext eGLContext = initParameters.sharedEgl14Context;
            if (eGLContext != null) {
                this.eglBase = new EglBase14(new EglBase14.Context(eGLContext), EglBase.CONFIG_RECORDABLE);
            } else {
                EGLContext eGLContext2 = initParameters.sharedEgl10Context;
                if (eGLContext2 != null) {
                    this.eglBase = new EglBase10(new EglBase10.Context(eGLContext2), EglBase.CONFIG_RECORDABLE);
                }
            }
            if (this.eglBase != null) {
                Surface createInputSurface = this.mediaCodec.createInputSurface();
                this.inputSurface = createInputSurface;
                this.eglBase.createSurface(createInputSurface);
                this.drawer = new GlRectDrawer();
                String str = TAG;
                Logging.i(str, "init egl done, ctx: " + this.eglBase.getEglBaseContext().getRealEglContext() + " hasSurface: " + this.eglBase.hasSurface());
                return;
            }
            Logging.e(TAG, "init egl failed, no shared context provided.");
        }
    }

    private static boolean isA50OrHigher() {
        return true;
    }

    public static boolean isAsyncModeSupported() {
        if (Build.VERSION.SDK_INT >= 23 && !Arrays.asList(ASYNC_EXCLUDED_MODELS).contains(Build.MODEL)) {
            return true;
        }
        return false;
    }

    public static int isH264HwHighProfileSupported() {
        return mH264SupportProfileHigh;
    }

    public static boolean isH264HwSupported() {
        try {
            if (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.e(TAG, "isH264HwSupported failed!");
            return false;
        }
    }

    public static boolean isH264HwSupportedUsingTextures() {
        try {
            if (hwEncoderDisabledTypes.contains("video/avc") || findHwEncoder("video/avc", supportedH264HwCodecPrefixes, supportedSurfaceColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.e(TAG, "isH264HwSupportedUsingTextures failed!");
            return false;
        }
    }

    public static boolean isH265HwSupported() {
        try {
            if (hwEncoderDisabledTypes.contains("video/hevc") || findHwEncoder("video/hevc", supportedH265HwCodecPrefixes, supportedColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.e(TAG, "isH265HwSupported failed!");
            return false;
        }
    }

    public static boolean isH265HwSupportedUsingTextures() {
        try {
            if (hwEncoderDisabledTypes.contains("video/hevc") || findHwEncoder("video/hevc", supportedH265HwCodecPrefixes, supportedSurfaceColorList) == null) {
                return false;
            }
            return true;
        } catch (Exception unused) {
            Logging.e(TAG, "isH265HwSupportedUsingTextures failed!");
            return false;
        }
    }

    private boolean isOnDedicatedHandlerThread() {
        HandlerThread handlerThread = this.dedicatedHandlerThread;
        if (handlerThread == null || handlerThread.getId() != Thread.currentThread().getId()) {
            return false;
        }
        return true;
    }

    public static boolean isQcomHWEncoder() {
        String str = codecOmxName;
        if (str == null || str.startsWith("OMX.qcom.")) {
            Logging.i(TAG, "Qualcomm HW encoder true");
            return true;
        }
        Logging.i(TAG, "Qualcomm HW encoder false");
        return false;
    }

    public static boolean isVp8HwSupported() {
        if (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findHwEncoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedColorList) == null) {
            return false;
        }
        return true;
    }

    public static boolean isVp8HwSupportedUsingTextures() {
        return !hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp8") && findHwEncoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedSurfaceColorList) != null;
    }

    public static boolean isVp9HwSupported() {
        if (hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findHwEncoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes, supportedColorList) == null) {
            return false;
        }
        return true;
    }

    public static boolean isVp9HwSupportedUsingTextures() {
        return !hwEncoderDisabledTypes.contains("video/x-vnd.on2.vp9") && findHwEncoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes, supportedSurfaceColorList) != null;
    }

    /* access modifiers changed from: private */
    public native void onAsyncEncodeFrameResult(long j10, boolean z10, OutputBufferInfo outputBufferInfo);

    private void releaseEglForEncoderIfNeeded() {
        if (this.eglBase != null) {
            if (!isOnDedicatedHandlerThread() || !this.eglAttachedOnDedicatedThread) {
                this.eglBase.makeCurrent();
            }
            GlRectDrawer glRectDrawer = this.drawer;
            if (glRectDrawer != null) {
                glRectDrawer.release();
                this.drawer = null;
            }
            this.eglBase.release();
            this.eglBase = null;
        }
        Surface surface = this.inputSurface;
        if (surface != null) {
            surface.release();
            this.inputSurface = null;
        }
        this.eglAttachedOnDedicatedThread = false;
    }

    public static void setErrorCallback(MediaCodecVideoEncoderErrorCallback mediaCodecVideoEncoderErrorCallback) {
        Logging.d(TAG, "Set error callback");
        errorCallback = mediaCodecVideoEncoderErrorCallback;
    }

    private int setRates(int i10, int i11) {
        boolean z10;
        if (!this.isInitialized) {
            Logging.e(TAG, "setRates: encoder is not initialized!");
            return -1;
        }
        String str = TAG;
        Logging.d(str, "setRates: " + i10 + " Kbps " + i11 + " fps");
        if (i11 <= 0 || i11 == this.lastSetFps) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (i11 <= 0) {
            i11 = this.lastSetFps;
        }
        this.lastSetFps = i11;
        int convertBitRate = convertBitRate(i10, i11);
        if (z10) {
            try {
                if (this.settingAdjustmentReset > 0 || this.chipProperties.bitrateAdjustmentType == BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT) {
                    this.converted_bps = convertBitRate;
                    return 0;
                }
            } catch (IllegalStateException e10) {
                Logging.e(TAG, "setRates failed", e10);
                return 0;
            }
        }
        String str2 = "[async] ";
        if (convertBitRate > this.converted_bps) {
            this.converted_bps = convertBitRate;
            Bundle bundle = new Bundle();
            bundle.putInt("video-bitrate", this.converted_bps);
            this.mediaCodec.setParameters(bundle);
            StringBuilder sb2 = new StringBuilder();
            if (!this.useAsyncMode) {
                str2 = "";
            }
            sb2.append(str2);
            sb2.append("setRates up to : ");
            sb2.append(this.converted_bps);
            sb2.append(" bps(converted) ");
            sb2.append(this.lastSetFps);
            sb2.append(" fps");
            Logging.i(str, sb2.toString());
            return 1;
        }
        int i12 = 25000;
        if (!this.chipProperties.chipName.startsWith("OMX.qcom.")) {
            i12 = 0;
        } else if (!this.qcomExceptionModel) {
            if (this.converted_bps <= 200000) {
                i12 = 15000;
            }
        }
        if (convertBitRate < this.converted_bps - i12) {
            this.converted_bps = convertBitRate;
            if (this.chipProperties.isNeedResetWhenDownBps) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - this.lastResetForQcomTimeMs < ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS) {
                    return 2;
                }
                this.lastResetForQcomTimeMs = elapsedRealtime;
                return 0;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt("video-bitrate", this.converted_bps);
            this.mediaCodec.setParameters(bundle2);
            StringBuilder sb3 = new StringBuilder();
            if (!this.useAsyncMode) {
                str2 = "";
            }
            sb3.append(str2);
            sb3.append("setRates down to : ");
            sb3.append(this.converted_bps);
            sb3.append(" bps(converted) ");
            sb3.append(this.lastSetFps);
            sb3.append(" fps");
            Logging.i(str, sb3.toString());
        }
        return 1;
    }

    private int supportedEncoderConfig(int i10, int i11, int i12, int i13) {
        return 0;
    }

    /* access modifiers changed from: private */
    public void verboseLog(String str) {
    }

    /* access modifiers changed from: package-private */
    public boolean checkKeyFrame(boolean z10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.hasPendingKeyFrame) {
            if (elapsedRealtime - this.lastKeyFrameTimeMs > ((long) this.keyFrameEncodeMinInterval)) {
                this.hasPendingKeyFrame = false;
                return true;
            }
        } else if (!z10) {
            return z10;
        } else {
            long j10 = this.lastKeyFrameTimeMs;
            if (j10 == 0 || elapsedRealtime - j10 > ((long) this.keyFrameEncodeMinInterval)) {
                return z10;
            }
            this.hasPendingKeyFrame = true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(0);
        } catch (IllegalStateException e10) {
            Logging.e(TAG, "dequeueIntputBuffer failed", e10);
            return -2;
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(21)
    public InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.callbackLock) {
            Iterator<Integer> it = this.availableInputIndexes.iterator();
            if (!it.hasNext()) {
                Logging.e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, (ByteBuffer) null);
            } else {
                try {
                    int intValue = it.next().intValue();
                    it.remove();
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e10) {
                    String str = TAG;
                    Logging.e(str, "codec exception: " + e10.getMessage());
                    inputBufferInfo = new InputBufferInfo(-2, (ByteBuffer) null);
                }
            }
        }
        verboseLog("dequeueInputBufferAvailable index: " + inputBufferInfo.index);
        return inputBufferInfo;
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public OutputBufferInfo dequeueOutputBuffer() {
        boolean z10;
        try {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0);
            if (dequeueOutputBuffer >= 0) {
                if ((bufferInfo.flags & 2) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    String str = TAG;
                    Logging.d(str, "Config frame generated. Offset: " + bufferInfo.offset + ". Size: " + bufferInfo.size);
                    this.configData = ByteBuffer.allocateDirect(bufferInfo.size);
                    this.outputBuffers[dequeueOutputBuffer].position(bufferInfo.offset);
                    this.outputBuffers[dequeueOutputBuffer].limit(bufferInfo.offset + bufferInfo.size);
                    this.configData.put(this.outputBuffers[dequeueOutputBuffer]);
                    this.mediaCodec.releaseOutputBuffer(dequeueOutputBuffer, false);
                    dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, 0);
                }
            }
            if (dequeueOutputBuffer >= 0) {
                return createOutputBufferInfo(bufferInfo, dequeueOutputBuffer, this.outputBuffers[dequeueOutputBuffer].duplicate());
            }
            if (dequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                return dequeueOutputBuffer();
            } else if (dequeueOutputBuffer == -2) {
                return dequeueOutputBuffer();
            } else {
                if (dequeueOutputBuffer == -1) {
                    return null;
                }
                throw new RuntimeException("dequeueOutputBuffer: " + dequeueOutputBuffer);
            }
        } catch (IllegalStateException e10) {
            Logging.e(TAG, "dequeueOutputBuffer failed", e10);
            return new OutputBufferInfo(-1, (ByteBuffer) null, false, -1, 0);
        }
    }

    /* access modifiers changed from: package-private */
    public void dumpIntoFile(OutputBufferInfo outputBufferInfo, VideoCodecType videoCodecType) {
        String format;
        if (this.fos == null) {
            try {
                if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                    format = String.format("/sdcard/java_dump_video_%d_%d.h264", new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)});
                } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                    format = String.format("/sdcard/java_dump_video_%d_%d.h265", new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)});
                } else {
                    format = String.format("/sdcard/java_dump_video_%d_%d.raw", new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height)});
                }
                this.fos = new FileOutputStream(format, true);
            } catch (Exception unused) {
                String str = TAG;
                Logging.i(str, "dumpIntoFile: failed to open " + null);
                return;
            }
        }
        if (outputBufferInfo != null && outputBufferInfo.index >= 0) {
            String str2 = TAG;
            Logging.i(str2, "Dump nal: " + outputBufferInfo.buffer);
            try {
                byte[] bArr = new byte[outputBufferInfo.buffer.remaining()];
                outputBufferInfo.buffer.get(bArr);
                this.fos.write(bArr, 0, outputBufferInfo.size);
            } catch (Exception e10) {
                Logging.e(TAG, "Run: 4.1 Exception ", e10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean encodeBuffer(boolean z10, int i10, int i11, int i12, long j10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("encodeBuffer isKeyframe: ");
        boolean z11 = z10;
        sb2.append(z10);
        sb2.append(" index: ");
        int i13 = i10;
        sb2.append(i10);
        verboseLog(sb2.toString());
        if (!this.isInitialized) {
            Logging.e(TAG, "encodeBuffer: encoder is not initialized!");
            return false;
        }
        boolean checkKeyFrame = checkKeyFrame(z10);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.lastKeyFrameTimeMs == 0) {
            this.lastKeyFrameTimeMs = elapsedRealtime;
        }
        this.outputFrameRotation = i12;
        if (!checkKeyFrame) {
            try {
                if (this.chipProperties.bitrateAdjustmentType != BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT && elapsedRealtime - this.lastKeyFrameTimeMs >= ((long) this.keyFrameIntervalInMsec)) {
                }
                this.mediaCodec.queueInputBuffer(i10, 0, i11, j10, 0);
                return true;
            } catch (IllegalStateException e10) {
                Logging.e(TAG, "encodeBuffer failed", e10);
                return false;
            }
        }
        if (checkKeyFrame) {
            Logging.i(TAG, "Sync frame request");
        }
        Bundle bundle = new Bundle();
        bundle.putInt("request-sync", 0);
        this.mediaCodec.setParameters(bundle);
        this.lastKeyFrameTimeMs = elapsedRealtime;
        this.mediaCodec.queueInputBuffer(i10, 0, i11, j10, 0);
        return true;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0080 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0086 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a7 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00bb A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00dc A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ef A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0109 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0126 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0140 A[Catch:{ RuntimeException -> 0x0058, all -> 0x0055 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x014a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean encodeTexture(boolean r23, int r24, int r25, float[] r26, int r27, int r28, int r29, int r30, int r31, boolean r32, long r33, java.lang.Runnable r35) {
        /*
            r22 = this;
            r1 = r22
            r0 = r31
            r2 = r33
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "encode texture, pts_us: "
            r4.append(r5)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r1.verboseLog(r4)
            boolean r4 = r1.isInitialized
            r5 = 0
            if (r4 != 0) goto L_0x002c
            java.lang.String r0 = TAG
            java.lang.String r2 = "encodeTexture: encoder is not initialized!"
            io.agora.rtc.internal.Logging.e(r0, r2)
            if (r35 == 0) goto L_0x002b
            r35.run()
        L_0x002b:
            return r5
        L_0x002c:
            boolean r4 = r22.checkKeyFrame(r23)
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r8 = r1.lastKeyFrameTimeMs
            r10 = 0
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 != 0) goto L_0x003e
            r1.lastKeyFrameTimeMs = r6
        L_0x003e:
            r8 = 1
            if (r4 != 0) goto L_0x005b
            io.agora.rtc.video.MediaCodecVideoEncoder$ChipProperties r9 = r1.chipProperties     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.video.MediaCodecVideoEncoder$BitrateAdjustmentType r9 = r9.bitrateAdjustmentType     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.video.MediaCodecVideoEncoder$BitrateAdjustmentType r10 = io.agora.rtc.video.MediaCodecVideoEncoder.BitrateAdjustmentType.ACTUAL_FRAMERATE_ADJUSTMENT     // Catch:{ RuntimeException -> 0x0058 }
            if (r9 == r10) goto L_0x0075
            long r9 = r1.lastKeyFrameTimeMs     // Catch:{ RuntimeException -> 0x0058 }
            long r9 = r6 - r9
            int r11 = r1.keyFrameIntervalInMsec     // Catch:{ RuntimeException -> 0x0058 }
            long r11 = (long) r11     // Catch:{ RuntimeException -> 0x0058 }
            int r13 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r13 < 0) goto L_0x0075
            goto L_0x005b
        L_0x0055:
            r0 = move-exception
            goto L_0x0170
        L_0x0058:
            r0 = move-exception
            goto L_0x014f
        L_0x005b:
            if (r4 == 0) goto L_0x0064
            java.lang.String r4 = TAG     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r9 = "Sync frame request"
            io.agora.rtc.internal.Logging.i(r4, r9)     // Catch:{ RuntimeException -> 0x0058 }
        L_0x0064:
            android.os.Bundle r4 = new android.os.Bundle     // Catch:{ RuntimeException -> 0x0058 }
            r4.<init>()     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r9 = "request-sync"
            r4.putInt(r9, r5)     // Catch:{ RuntimeException -> 0x0058 }
            android.media.MediaCodec r9 = r1.mediaCodec     // Catch:{ RuntimeException -> 0x0058 }
            r9.setParameters(r4)     // Catch:{ RuntimeException -> 0x0058 }
            r1.lastKeyFrameTimeMs = r6     // Catch:{ RuntimeException -> 0x0058 }
        L_0x0075:
            java.lang.String r4 = "makeCurrent@enc"
            io.agora.rtc.internal.ATrace.beginSection(r4)     // Catch:{ RuntimeException -> 0x0058 }
            boolean r4 = r22.isOnDedicatedHandlerThread()     // Catch:{ RuntimeException -> 0x0058 }
            if (r4 != 0) goto L_0x0086
            io.agora.rtc.gl.EglBase r6 = r1.eglBase     // Catch:{ RuntimeException -> 0x0058 }
            r6.makeCurrent()     // Catch:{ RuntimeException -> 0x0058 }
            goto L_0x0091
        L_0x0086:
            boolean r6 = r1.eglAttachedOnDedicatedThread     // Catch:{ RuntimeException -> 0x0058 }
            if (r6 != 0) goto L_0x0091
            io.agora.rtc.gl.EglBase r6 = r1.eglBase     // Catch:{ RuntimeException -> 0x0058 }
            r6.makeCurrent()     // Catch:{ RuntimeException -> 0x0058 }
            r1.eglAttachedOnDedicatedThread = r8     // Catch:{ RuntimeException -> 0x0058 }
        L_0x0091:
            io.agora.rtc.internal.ATrace.endSection()     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r6 = "glClear@enc"
            io.agora.rtc.internal.ATrace.beginSection(r6)     // Catch:{ RuntimeException -> 0x0058 }
            r6 = 16384(0x4000, float:2.2959E-41)
            android.opengl.GLES20.glClear(r6)     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.internal.ATrace.endSection()     // Catch:{ RuntimeException -> 0x0058 }
            android.graphics.Matrix r6 = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(r26)     // Catch:{ RuntimeException -> 0x0058 }
            if (r32 == 0) goto L_0x00dc
            r7 = 90
            if (r0 == r7) goto L_0x00b5
            r7 = 270(0x10e, float:3.78E-43)
            if (r0 != r7) goto L_0x00b0
            goto L_0x00b5
        L_0x00b0:
            r7 = r27
            r9 = r28
            goto L_0x00b9
        L_0x00b5:
            r9 = r27
            r7 = r28
        L_0x00b9:
            if (r0 == 0) goto L_0x00d9
            android.graphics.Matrix r10 = r1.rotateMatrix     // Catch:{ RuntimeException -> 0x0058 }
            r10.reset()     // Catch:{ RuntimeException -> 0x0058 }
            android.graphics.Matrix r10 = r1.rotateMatrix     // Catch:{ RuntimeException -> 0x0058 }
            r11 = 1056964608(0x3f000000, float:0.5)
            r10.preTranslate(r11, r11)     // Catch:{ RuntimeException -> 0x0058 }
            android.graphics.Matrix r10 = r1.rotateMatrix     // Catch:{ RuntimeException -> 0x0058 }
            float r11 = (float) r0     // Catch:{ RuntimeException -> 0x0058 }
            r10.preRotate(r11)     // Catch:{ RuntimeException -> 0x0058 }
            android.graphics.Matrix r10 = r1.rotateMatrix     // Catch:{ RuntimeException -> 0x0058 }
            r11 = -1090519040(0xffffffffbf000000, float:-0.5)
            r10.preTranslate(r11, r11)     // Catch:{ RuntimeException -> 0x0058 }
            android.graphics.Matrix r10 = r1.rotateMatrix     // Catch:{ RuntimeException -> 0x0058 }
            r6.preConcat(r10)     // Catch:{ RuntimeException -> 0x0058 }
        L_0x00d9:
            r14 = r7
            r15 = r9
            goto L_0x00e0
        L_0x00dc:
            r14 = r27
            r15 = r28
        L_0x00e0:
            float[] r13 = io.agora.rtc.gl.RendererCommon.convertMatrixFromAndroidGraphicsMatrix(r6)     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r6 = "draw@enc"
            io.agora.rtc.internal.ATrace.beginSection(r6)     // Catch:{ RuntimeException -> 0x0058 }
            r6 = 10
            r7 = r25
            if (r7 != r6) goto L_0x0109
            r1.memoryType = r6     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.gl.GlRectDrawer r11 = r1.drawer     // Catch:{ RuntimeException -> 0x0058 }
            r16 = 0
            r17 = 0
            int r6 = r1.width     // Catch:{ RuntimeException -> 0x0058 }
            int r7 = r1.height     // Catch:{ RuntimeException -> 0x0058 }
            r12 = r24
            r18 = r6
            r19 = r7
            r20 = r29
            r21 = r30
            r11.drawRgb(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ RuntimeException -> 0x0058 }
            goto L_0x0124
        L_0x0109:
            r6 = 11
            r1.memoryType = r6     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.gl.GlRectDrawer r11 = r1.drawer     // Catch:{ RuntimeException -> 0x0058 }
            r16 = 0
            r17 = 0
            int r6 = r1.width     // Catch:{ RuntimeException -> 0x0058 }
            int r7 = r1.height     // Catch:{ RuntimeException -> 0x0058 }
            r12 = r24
            r18 = r6
            r19 = r7
            r20 = r29
            r21 = r30
            r11.drawOes(r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)     // Catch:{ RuntimeException -> 0x0058 }
        L_0x0124:
            if (r32 == 0) goto L_0x0127
            r0 = 0
        L_0x0127:
            r1.outputFrameRotation = r0     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.internal.ATrace.endSection()     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r0 = "swapBuffers@enc"
            io.agora.rtc.internal.ATrace.beginSection(r0)     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.gl.EglBase r0 = r1.eglBase     // Catch:{ RuntimeException -> 0x0058 }
            r0.swapBuffers()     // Catch:{ RuntimeException -> 0x0058 }
            io.agora.rtc.internal.ATrace.endSection()     // Catch:{ RuntimeException -> 0x0058 }
            java.lang.String r0 = "detachCurrent"
            io.agora.rtc.internal.ATrace.beginSection(r0)     // Catch:{ RuntimeException -> 0x0058 }
            if (r4 != 0) goto L_0x0145
            io.agora.rtc.gl.EglBase r0 = r1.eglBase     // Catch:{ RuntimeException -> 0x0058 }
            r0.detachCurrent()     // Catch:{ RuntimeException -> 0x0058 }
        L_0x0145:
            io.agora.rtc.internal.ATrace.endSection()     // Catch:{ RuntimeException -> 0x0058 }
            if (r35 == 0) goto L_0x014d
            r35.run()
        L_0x014d:
            r5 = 1
            goto L_0x015b
        L_0x014f:
            java.lang.String r4 = TAG     // Catch:{ all -> 0x0055 }
            java.lang.String r6 = "encodeTexture failed"
            io.agora.rtc.internal.Logging.e(r4, r6, r0)     // Catch:{ all -> 0x0055 }
            if (r35 == 0) goto L_0x015b
            r35.run()
        L_0x015b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "done encoding texture, pts_us: "
            r0.append(r4)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.verboseLog(r0)
            return r5
        L_0x0170:
            if (r35 == 0) goto L_0x0175
            r35.run()
        L_0x0175:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoEncoder.encodeTexture(boolean, int, int, float[], int, int, int, int, int, boolean, long, java.lang.Runnable):boolean");
    }

    /* access modifiers changed from: package-private */
    public boolean encodeTextureBuffer(VideoFrame.TextureBuffer textureBuffer, boolean z10, int i10, int i11, int i12, boolean z11, long j10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("encodeTextureBuffer: ");
        VideoFrame.TextureBuffer textureBuffer2 = textureBuffer;
        sb2.append(textureBuffer);
        sb2.append(" isKeyframe: ");
        final boolean z12 = z10;
        sb2.append(z10);
        sb2.append(" rotation: ");
        final int i13 = i12;
        sb2.append(i13);
        sb2.append(" pts_us: ");
        final long j11 = j10;
        sb2.append(j11);
        sb2.append(" this: ");
        sb2.append(this);
        verboseLog(sb2.toString());
        textureBuffer.retain();
        final VideoFrame.TextureBuffer textureBuffer3 = textureBuffer;
        final int i14 = i10;
        final int i15 = i11;
        final boolean z13 = z11;
        try {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(this.dedicatedHandler, new Callable<Boolean>() {
                public Boolean call() throws Exception {
                    return Boolean.valueOf(MediaCodecVideoEncoder.this.encodeTexture(z12, textureBuffer3.getTextureId(), VideoFrame.getAgoraFormat(textureBuffer3), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer3.getTransformMatrix()), textureBuffer3.getWidth(), textureBuffer3.getHeight(), i14, i15, i13, z13, j11, new Runnable() {
                        public void run() {
                            MediaCodecVideoEncoder mediaCodecVideoEncoder = MediaCodecVideoEncoder.this;
                            mediaCodecVideoEncoder.verboseLog("releasing " + textureBuffer3);
                            textureBuffer3.release();
                        }
                    }));
                }
            })).booleanValue();
        } catch (Exception e10) {
            String str = TAG;
            Logging.e(str, "encode texture buffer exception: " + e10);
            textureBuffer.release();
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public ByteBuffer[] getInputBuffers() {
        ByteBuffer[] inputBuffers = this.mediaCodec.getInputBuffers();
        String str = TAG;
        Logging.d(str, "Input buffers: " + inputBuffers.length);
        return inputBuffers;
    }

    /* access modifiers changed from: package-private */
    public int getOutputFrameRotation() {
        return this.outputFrameRotation;
    }

    /* access modifiers changed from: package-private */
    public boolean initEncoder(final InitParameters initParameters) {
        String str;
        boolean z10 = initParameters.useAsyncMode;
        this.useAsyncMode = z10;
        if (z10 || initParameters.useSurface) {
            if (this.dedicatedHandlerThread == null) {
                HandlerThread handlerThread = new HandlerThread("encodeHandler");
                this.dedicatedHandlerThread = handlerThread;
                handlerThread.start();
            }
            this.dedicatedHandler = new Handler(this.dedicatedHandlerThread.getLooper());
        }
        AnonymousClass1 r02 = new Callable<Boolean>() {
            public Boolean call() throws Exception {
                boolean access$000 = MediaCodecVideoEncoder.this.doInitEncoder(initParameters);
                if (!access$000) {
                    InitParameters initParameters = initParameters;
                    if (initParameters.fallbackToBaselineProfile && initParameters.profile != 66) {
                        initParameters.profile = 66;
                        Logging.w(MediaCodecVideoEncoder.TAG, "Init encoder: retry with baseline profile");
                        access$000 = MediaCodecVideoEncoder.this.doInitEncoder(initParameters);
                    }
                }
                return Boolean.valueOf(access$000);
            }
        };
        boolean z11 = false;
        Handler handler = this.dedicatedHandler;
        if (handler != null) {
            z11 = ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, r02)).booleanValue();
        } else {
            try {
                z11 = ((Boolean) r02.call()).booleanValue();
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        String str2 = TAG;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Init encoder done: ");
        if (z11) {
            str = FirebaseAnalytics.Param.SUCCESS;
        } else {
            str = "failed";
        }
        sb2.append(str);
        Logging.i(str2, sb2.toString());
        return z11;
    }

    /* access modifiers changed from: package-private */
    public void nativeCreate(long j10) {
        this.nativeHandle = j10;
        String str = TAG;
        Logging.i(str, "nativeCreate handle: " + j10);
    }

    /* access modifiers changed from: package-private */
    public void nativeDestroy() {
        Logging.i(TAG, "nativeDestroy");
        HandlerThread handlerThread = this.dedicatedHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.dedicatedHandlerThread = null;
        }
        this.dedicatedHandler = null;
        this.nativeHandle = 0;
    }

    /* access modifiers changed from: package-private */
    public void release() {
        Logging.i(TAG, "Java releaseEncoder");
        AnonymousClass3 r02 = new Runnable() {
            public void run() {
                if (MediaCodecVideoEncoder.this.useAsyncMode) {
                    synchronized (MediaCodecVideoEncoder.this.callbackLock) {
                        MediaCodecVideoEncoder.this.availableInputIndexes.clear();
                        if (MediaCodecVideoEncoder.this.asyncEncoderCallback != null) {
                            MediaCodecVideoEncoder.this.asyncEncoderCallback.stale = true;
                        }
                        MediaCodecVideoEncoder.this.doReleaseEncoder();
                    }
                    return;
                }
                MediaCodecVideoEncoder.this.doReleaseEncoder();
            }
        };
        Handler handler = this.dedicatedHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, (Runnable) r02);
        } else {
            r02.run();
        }
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public boolean releaseOutputBuffer(int i10) {
        verboseLog("releaseOutputBuffer: " + i10);
        try {
            this.mediaCodec.releaseOutputBuffer(i10, false);
            return true;
        } catch (IllegalStateException e10) {
            Logging.e(TAG, "releaseOutputBuffer failed", e10);
            return false;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean encodeTexture(boolean z10, int i10, int i11, float[] fArr, int i12, int i13, int i14, int i15, int i16, long j10) {
        return encodeTexture(z10, i10, i11, fArr, i12, i13, i14, i15, i16, true, j10, (Runnable) null);
    }
}
