package io.agora.rtc.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Surface;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.SurfaceTextureHelper;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class MediaCodecVideoDecoder extends MediaCodecBase {
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int DEQUEUE_INPUT_TIMEOUT = 100000;
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String H265_MIME_TYPE = "video/hevc";
    private static final long MAX_DECODE_TIME_MS = 2000;
    private static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    private static final int MAX_TEXTURE_BUFFER_COUNT = 16;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "MediaCodecVideoDecoder";
    private static final boolean VERBOSE = false;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static AtomicInteger currentInstances = new AtomicInteger(0);
    private static MediaCodecVideoDecoderErrorCallback errorCallback;
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static boolean preferGoogleSoftwareDecoder = false;
    private static MediaCodecVideoDecoder runningInstance;
    private static final List<Integer> supportedColorList = Arrays.asList(new Integer[]{19, 21, 2141391872, Integer.valueOf(COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m)});
    private static final List<Integer> supportedColorListAddOn = Arrays.asList(new Integer[]{2135033992});
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.NVT."};
    private static final String[] supportedH265HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.rk.", "OMX.sprd.", "OMX.amlogic.", "OMX.IMG.TOPAZ.", "OMX.IMG.MSVDX.", "OMX.hisi.", "OMX.k3.", "OMX.allwinner.", "OMX.MTK.", "OMX.Nvidia.", "OMX.Intel.", "OMX.MS.", "OMX.google."};
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private HandlerThread asyncHandlerThread;
    private String codecName;
    private int colorFormat;
    private int cropHeight;
    private int cropWidth;
    private final Queue<TimeStamps> decodeStartTimeMsQueue = new ConcurrentLinkedQueue();
    private MediaCodecDecoderCallback decoderCallback = null;
    /* access modifiers changed from: private */
    public final Queue<DecodedOutputBuffer> dequeuedSurfaceOutputBuffers = new ConcurrentLinkedQueue();
    private int droppedFrames;
    private boolean hasDecodedFirstFrame;
    private int height;
    ByteBuffer[] inputBuffers;
    private boolean isOMXHisi;
    /* access modifiers changed from: private */
    public MediaCodec mediaCodec;
    private Thread mediaCodecThread;
    /* access modifiers changed from: private */
    public long nativeHandle;
    ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;
    private int supportCodecs;
    private int supportInstances = 1;
    private Surface surface = null;
    private SurfaceTextureHelper surfaceTextureHelper;
    private TextureListener textureListener;
    private boolean useAsyncMode = false;
    /* access modifiers changed from: private */
    public boolean useSurface;
    private int width;

    private static class DecodedOutputBuffer {
        public final ByteBuffer buffer;
        /* access modifiers changed from: private */
        public final long bufferedFrames;
        /* access modifiers changed from: private */
        public final long decodeTimeMs;
        /* access modifiers changed from: private */
        public final long endDecodeTimeMs;
        private final int imageFormat;
        /* access modifiers changed from: private */
        public final int index;
        /* access modifiers changed from: private */
        public final long ntpTimeStampMs;
        private final int offset;
        /* access modifiers changed from: private */
        public final long presentationTimeStampMs;
        private final int size;
        /* access modifiers changed from: private */
        public final long timeStamp;

        public DecodedOutputBuffer(int i10, ByteBuffer byteBuffer, int i11, int i12, int i13, long j10, long j11, long j12, long j13, long j14, long j15) {
            this.index = i10;
            this.offset = i11;
            this.size = i12;
            this.buffer = byteBuffer;
            this.imageFormat = i13;
            this.presentationTimeStampMs = j10;
            this.timeStamp = j11;
            this.ntpTimeStampMs = j12;
            this.decodeTimeMs = j13;
            this.endDecodeTimeMs = j14;
            this.bufferedFrames = j15;
        }
    }

    private static class DecodedTextureBuffer {
        private final long bufferedFrames;
        private final long decodeTimeMs;
        private final long frameDelayMs;
        private final long ntpTimeStampMs;
        private final long presentationTimeStampMs;
        VideoFrame.TextureBuffer textureBuffer;
        private final long timeStamp;
        private final float[] transformMatrix;

        public DecodedTextureBuffer(float[] fArr, long j10, long j11, long j12, long j13, long j14, VideoFrame.TextureBuffer textureBuffer2, long j15) {
            this.transformMatrix = fArr;
            this.presentationTimeStampMs = j10;
            this.timeStamp = j11;
            this.ntpTimeStampMs = j12;
            this.decodeTimeMs = j13;
            this.frameDelayMs = j14;
            this.textureBuffer = textureBuffer2;
            this.bufferedFrames = j15;
        }
    }

    private static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i10) {
            this.codecName = str;
            this.colorFormat = i10;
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
    class MediaCodecDecoderCallback extends MediaCodec.Callback implements TextureListener.DecodedTextureBufferCallback {
        final LinkedHashSet<Integer> availableInputIndexes = new LinkedHashSet<>();
        boolean isObsolete = false;

        MediaCodecDecoderCallback() {
        }

        public void onDecodedTextureBufferAvailable(DecodedTextureBuffer decodedTextureBuffer) {
            MediaCodecVideoDecoder.this.MaybeRenderDecodedTextureBuffer();
            MediaCodecVideoDecoder mediaCodecVideoDecoder = MediaCodecVideoDecoder.this;
            mediaCodecVideoDecoder.deliverOutputTextureReady(decodedTextureBuffer, mediaCodecVideoDecoder.nativeHandle);
        }

        public void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
            Logging.e(MediaCodecVideoDecoder.TAG, "onError " + codecException);
        }

        public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
            synchronized (this.availableInputIndexes) {
                this.availableInputIndexes.add(Integer.valueOf(i10));
                this.availableInputIndexes.notifyAll();
            }
        }

        /* JADX WARNING: Code restructure failed: missing block: B:31:0x0097, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onOutputBufferAvailable(android.media.MediaCodec r5, int r6, android.media.MediaCodec.BufferInfo r7) {
            /*
                r4 = this;
                monitor-enter(r4)
                boolean r5 = r4.isObsolete     // Catch:{ all -> 0x0098 }
                if (r5 == 0) goto L_0x000e
                java.lang.String r5 = "MediaCodecVideoDecoder"
                java.lang.String r6 = "discarding output as this callback is obsolete."
                io.agora.rtc.internal.Logging.w(r5, r6)     // Catch:{ all -> 0x0098 }
                monitor-exit(r4)     // Catch:{ all -> 0x0098 }
                return
            L_0x000e:
                io.agora.rtc.video.MediaCodecVideoDecoder r5 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                int r5 = r5.getBufferColorFormat(r6)     // Catch:{ all -> 0x0098 }
                io.agora.rtc.video.MediaCodecVideoDecoder r0 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                boolean r0 = r0.useSurface     // Catch:{ all -> 0x0098 }
                r1 = 0
                if (r0 != 0) goto L_0x0075
                io.agora.rtc.video.MediaCodecVideoDecoder r0 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ IllegalStateException -> 0x005c }
                android.media.MediaCodec r0 = r0.mediaCodec     // Catch:{ IllegalStateException -> 0x005c }
                java.nio.ByteBuffer r0 = r0.getOutputBuffer(r6)     // Catch:{ IllegalStateException -> 0x005c }
                if (r0 != 0) goto L_0x0041
                java.lang.String r5 = "MediaCodecVideoDecoder"
                java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0098 }
                r7.<init>()     // Catch:{ all -> 0x0098 }
                java.lang.String r0 = "failed to get output buffer, index: "
                r7.append(r0)     // Catch:{ all -> 0x0098 }
                r7.append(r6)     // Catch:{ all -> 0x0098 }
                java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x0098 }
                io.agora.rtc.internal.Logging.e(r5, r6)     // Catch:{ all -> 0x0098 }
                monitor-exit(r4)     // Catch:{ all -> 0x0098 }
                return
            L_0x0041:
                io.agora.rtc.video.MediaCodecVideoDecoder r2 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                io.agora.rtc.video.MediaCodecVideoDecoder$DecodedOutputBuffer r5 = r2.handleOutputBufferAvailable(r6, r0, r7, r5)     // Catch:{ all -> 0x0098 }
                if (r5 == 0) goto L_0x0052
                io.agora.rtc.video.MediaCodecVideoDecoder r7 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                long r2 = r7.nativeHandle     // Catch:{ all -> 0x0098 }
                r7.deliverOutputYuvReady(r5, r2)     // Catch:{ all -> 0x0098 }
            L_0x0052:
                io.agora.rtc.video.MediaCodecVideoDecoder r5 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                android.media.MediaCodec r5 = r5.mediaCodec     // Catch:{ all -> 0x0098 }
                r5.releaseOutputBuffer(r6, r1)     // Catch:{ all -> 0x0098 }
                goto L_0x0096
            L_0x005c:
                r5 = move-exception
                java.lang.String r7 = "MediaCodecVideoDecoder"
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ all -> 0x0098 }
                r0.<init>()     // Catch:{ all -> 0x0098 }
                java.lang.String r1 = "getOutputBuffer exception, index: "
                r0.append(r1)     // Catch:{ all -> 0x0098 }
                r0.append(r6)     // Catch:{ all -> 0x0098 }
                java.lang.String r6 = r0.toString()     // Catch:{ all -> 0x0098 }
                io.agora.rtc.internal.Logging.e(r7, r6, r5)     // Catch:{ all -> 0x0098 }
                monitor-exit(r4)     // Catch:{ all -> 0x0098 }
                return
            L_0x0075:
                io.agora.rtc.video.MediaCodecVideoDecoder r0 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                r2 = 0
                io.agora.rtc.video.MediaCodecVideoDecoder$DecodedOutputBuffer r5 = r0.handleOutputBufferAvailable(r6, r2, r7, r5)     // Catch:{ all -> 0x0098 }
                if (r5 != 0) goto L_0x0088
                io.agora.rtc.video.MediaCodecVideoDecoder r5 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                android.media.MediaCodec r5 = r5.mediaCodec     // Catch:{ all -> 0x0098 }
                r5.releaseOutputBuffer(r6, r1)     // Catch:{ all -> 0x0098 }
                goto L_0x0096
            L_0x0088:
                io.agora.rtc.video.MediaCodecVideoDecoder r6 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                java.util.Queue r6 = r6.dequeuedSurfaceOutputBuffers     // Catch:{ all -> 0x0098 }
                r6.offer(r5)     // Catch:{ all -> 0x0098 }
                io.agora.rtc.video.MediaCodecVideoDecoder r5 = io.agora.rtc.video.MediaCodecVideoDecoder.this     // Catch:{ all -> 0x0098 }
                r5.MaybeRenderDecodedTextureBuffer()     // Catch:{ all -> 0x0098 }
            L_0x0096:
                monitor-exit(r4)     // Catch:{ all -> 0x0098 }
                return
            L_0x0098:
                r5 = move-exception
                monitor-exit(r4)     // Catch:{ all -> 0x0098 }
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoDecoder.MediaCodecDecoderCallback.onOutputBufferAvailable(android.media.MediaCodec, int, android.media.MediaCodec$BufferInfo):void");
        }

        public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
            Logging.w(MediaCodecVideoDecoder.TAG, "onOutputFormatChanged " + mediaFormat);
            MediaCodecVideoDecoder.this.handleOutputFormatChanged(mediaFormat);
        }
    }

    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i10);
    }

    private static class TextureListener implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
        private final Queue<DecodedOutputBuffer> decodedOutputBuffers;
        private final DecodedTextureBufferCallback decodedTextureBufferCallback;
        private final Queue<DecodedTextureBuffer> decodedTextureBuffers;
        private int height;
        private final Object newFrameLock = new Object();
        private final SurfaceTextureHelper surfaceTextureHelper;
        private int width;

        private interface DecodedTextureBufferCallback {
            void onDecodedTextureBufferAvailable(DecodedTextureBuffer decodedTextureBuffer);
        }

        public TextureListener(SurfaceTextureHelper surfaceTextureHelper2, DecodedTextureBufferCallback decodedTextureBufferCallback2) {
            LinkedList linkedList = new LinkedList();
            this.decodedOutputBuffers = linkedList;
            this.decodedTextureBuffers = new LinkedList();
            this.surfaceTextureHelper = surfaceTextureHelper2;
            surfaceTextureHelper2.startListening(this);
            linkedList.clear();
            this.decodedTextureBufferCallback = decodedTextureBufferCallback2;
        }

        public void addBufferToRender(DecodedOutputBuffer decodedOutputBuffer) {
            synchronized (this.newFrameLock) {
                this.decodedOutputBuffers.offer(decodedOutputBuffer);
            }
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(4:7|8|9|10) */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x001b */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public io.agora.rtc.video.MediaCodecVideoDecoder.DecodedTextureBuffer dequeueTextureBuffer() {
            /*
                r4 = this;
                java.lang.Object r0 = r4.newFrameLock
                monitor-enter(r0)
                java.util.Queue<io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer> r1 = r4.decodedTextureBuffers     // Catch:{ all -> 0x002c }
                boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x002c }
                if (r1 == 0) goto L_0x0022
                java.util.Queue<io.agora.rtc.video.MediaCodecVideoDecoder$DecodedOutputBuffer> r1 = r4.decodedOutputBuffers     // Catch:{ all -> 0x002c }
                boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x002c }
                if (r1 != 0) goto L_0x0022
                java.lang.Object r1 = r4.newFrameLock     // Catch:{ InterruptedException -> 0x001b }
                r2 = 6
                long r2 = (long) r2     // Catch:{ InterruptedException -> 0x001b }
                r1.wait(r2)     // Catch:{ InterruptedException -> 0x001b }
                goto L_0x0022
            L_0x001b:
                java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x002c }
                r1.interrupt()     // Catch:{ all -> 0x002c }
            L_0x0022:
                java.util.Queue<io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer> r1 = r4.decodedTextureBuffers     // Catch:{ all -> 0x002c }
                java.lang.Object r1 = r1.poll()     // Catch:{ all -> 0x002c }
                io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer r1 = (io.agora.rtc.video.MediaCodecVideoDecoder.DecodedTextureBuffer) r1     // Catch:{ all -> 0x002c }
                monitor-exit(r0)     // Catch:{ all -> 0x002c }
                return r1
            L_0x002c:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x002c }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoDecoder.TextureListener.dequeueTextureBuffer():io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer");
        }

        public boolean isWaitingForTexture() {
            return false;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0068, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onTextureFrameAvailable(int r21, float[] r22, long r23) {
            /*
                r20 = this;
                r1 = r20
                java.lang.Object r2 = r1.newFrameLock
                monitor-enter(r2)
                java.util.Queue<io.agora.rtc.video.MediaCodecVideoDecoder$DecodedOutputBuffer> r0 = r1.decodedOutputBuffers     // Catch:{ all -> 0x0069 }
                java.lang.Object r0 = r0.poll()     // Catch:{ all -> 0x0069 }
                io.agora.rtc.video.MediaCodecVideoDecoder$DecodedOutputBuffer r0 = (io.agora.rtc.video.MediaCodecVideoDecoder.DecodedOutputBuffer) r0     // Catch:{ all -> 0x0069 }
                if (r0 != 0) goto L_0x0018
                java.lang.String r0 = "MediaCodecVideoDecoder"
                java.lang.String r3 = "texture_dec:null output buffer."
                io.agora.rtc.internal.Logging.d(r0, r3)     // Catch:{ all -> 0x0069 }
                monitor-exit(r2)     // Catch:{ all -> 0x0069 }
                return
            L_0x0018:
                io.agora.rtc.gl.SurfaceTextureHelper r3 = r1.surfaceTextureHelper     // Catch:{ all -> 0x0069 }
                int r4 = r1.width     // Catch:{ all -> 0x0069 }
                int r5 = r1.height     // Catch:{ all -> 0x0069 }
                android.graphics.Matrix r6 = io.agora.rtc.gl.RendererCommon.convertMatrixToAndroidGraphicsMatrix(r22)     // Catch:{ all -> 0x0069 }
                io.agora.rtc.gl.VideoFrame$TextureBuffer r3 = r3.createTextureBuffer(r4, r5, r6)     // Catch:{ all -> 0x0069 }
                io.agora.rtc.gl.SurfaceTextureHelper r4 = r1.surfaceTextureHelper     // Catch:{ all -> 0x0069 }
                io.agora.rtc.gl.VideoFrame$TextureBuffer r17 = r4.textureCopy(r3)     // Catch:{ all -> 0x0069 }
                r3.release()     // Catch:{ all -> 0x0069 }
                io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer r3 = new io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer     // Catch:{ all -> 0x0069 }
                long r7 = r0.presentationTimeStampMs     // Catch:{ all -> 0x0069 }
                long r9 = r0.timeStamp     // Catch:{ all -> 0x0069 }
                long r11 = r0.ntpTimeStampMs     // Catch:{ all -> 0x0069 }
                long r13 = r0.decodeTimeMs     // Catch:{ all -> 0x0069 }
                long r4 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x0069 }
                long r15 = r0.endDecodeTimeMs     // Catch:{ all -> 0x0069 }
                long r15 = r4 - r15
                long r18 = r0.bufferedFrames     // Catch:{ all -> 0x0069 }
                r5 = r3
                r6 = r22
                r5.<init>(r6, r7, r9, r11, r13, r15, r17, r18)     // Catch:{ all -> 0x0069 }
                io.agora.rtc.video.MediaCodecVideoDecoder$TextureListener$DecodedTextureBufferCallback r0 = r1.decodedTextureBufferCallback     // Catch:{ all -> 0x0069 }
                if (r0 == 0) goto L_0x005d
                r0.onDecodedTextureBufferAvailable(r3)     // Catch:{ all -> 0x0069 }
                goto L_0x0067
            L_0x005d:
                java.util.Queue<io.agora.rtc.video.MediaCodecVideoDecoder$DecodedTextureBuffer> r0 = r1.decodedTextureBuffers     // Catch:{ all -> 0x0069 }
                r0.offer(r3)     // Catch:{ all -> 0x0069 }
                java.lang.Object r0 = r1.newFrameLock     // Catch:{ all -> 0x0069 }
                r0.notifyAll()     // Catch:{ all -> 0x0069 }
            L_0x0067:
                monitor-exit(r2)     // Catch:{ all -> 0x0069 }
                return
            L_0x0069:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0069 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoDecoder.TextureListener.onTextureFrameAvailable(int, float[], long):void");
        }

        public void release() {
            this.surfaceTextureHelper.stopListening();
            synchronized (this.newFrameLock) {
                this.surfaceTextureHelper.returnTextureFrame();
                this.decodedOutputBuffers.clear();
                for (DecodedTextureBuffer decodedTextureBuffer : this.decodedTextureBuffers) {
                    VideoFrame.TextureBuffer textureBuffer = decodedTextureBuffer.textureBuffer;
                    if (textureBuffer != null) {
                        textureBuffer.release();
                    }
                }
                this.decodedTextureBuffers.clear();
            }
        }

        public void updateResolution(int i10, int i11) {
            this.width = i10;
            this.height = i11;
        }
    }

    private static class TimeStamps {
        /* access modifiers changed from: private */
        public final long decodeStartTimeMs;
        /* access modifiers changed from: private */
        public final long ntpTimeStamp;
        /* access modifiers changed from: private */
        public final long timeStamp;

        public TimeStamps(long j10, long j11, long j12) {
            this.decodeStartTimeMs = j10;
            this.timeStamp = j11;
            this.ntpTimeStamp = j12;
        }
    }

    public enum VideoCodecType {
        VIDEO_CODEC_VP8,
        VIDEO_CODEC_VP9,
        VIDEO_CODEC_H264,
        VIDEO_CODEC_H265
    }

    /* access modifiers changed from: private */
    public void MaybeRenderDecodedTextureBuffer() {
        DecodedOutputBuffer poll;
        if (!this.textureListener.isWaitingForTexture() && (poll = this.dequeuedSurfaceOutputBuffers.poll()) != null) {
            this.textureListener.addBufferToRender(poll);
            this.textureListener.updateResolution(this.cropWidth, this.cropHeight);
            this.mediaCodec.releaseOutputBuffer(poll.index, true);
        }
    }

    /* access modifiers changed from: private */
    public native void deliverOutputTextureReady(DecodedTextureBuffer decodedTextureBuffer, long j10);

    /* access modifiers changed from: private */
    public native void deliverOutputYuvReady(DecodedOutputBuffer decodedOutputBuffer, long j10);

    private int dequeueInputBuffer() {
        try {
            return this.mediaCodec.dequeueInputBuffer(100000);
        } catch (IllegalStateException e10) {
            Logging.e(TAG, "dequeueIntputBuffer failed", e10);
            return -2;
        }
    }

    @TargetApi(21)
    private InputBufferInfo dequeueInputBufferAvailable() {
        InputBufferInfo inputBufferInfo;
        synchronized (this.decoderCallback.availableInputIndexes) {
            if (this.decoderCallback.availableInputIndexes.isEmpty()) {
                try {
                    this.decoderCallback.availableInputIndexes.wait(100000);
                } catch (InterruptedException e10) {
                    e10.printStackTrace();
                }
            }
            Iterator<Integer> it = this.decoderCallback.availableInputIndexes.iterator();
            if (!it.hasNext()) {
                Logging.e(TAG, "no input buffer available");
                inputBufferInfo = new InputBufferInfo(-1, (ByteBuffer) null);
            } else {
                int intValue = it.next().intValue();
                it.remove();
                try {
                    inputBufferInfo = new InputBufferInfo(intValue, this.mediaCodec.getInputBuffer(intValue));
                } catch (IllegalStateException e11) {
                    Logging.e(TAG, "failed to get input buffer for index " + intValue + " : " + e11);
                    inputBufferInfo = new InputBufferInfo(-2, (ByteBuffer) null);
                }
            }
        }
        return inputBufferInfo;
    }

    private DecodedOutputBuffer dequeueOutputBuffer(int i10) {
        if (this.decodeStartTimeMsQueue.isEmpty()) {
            return null;
        }
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int dequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros((long) i10));
            if (dequeueOutputBuffer == -3) {
                this.outputBuffers = this.mediaCodec.getOutputBuffers();
                Logging.i(TAG, "Decoder output buffers changed: " + this.outputBuffers.length);
                if (this.hasDecodedFirstFrame) {
                    throw new RuntimeException("Unexpected output buffer change event.");
                }
            } else if (dequeueOutputBuffer == -2) {
                handleOutputFormatChanged(this.mediaCodec.getOutputFormat());
            } else if (dequeueOutputBuffer != -1) {
                return handleOutputBufferAvailable(dequeueOutputBuffer, this.outputBuffers[dequeueOutputBuffer], bufferInfo, getBufferColorFormat(dequeueOutputBuffer));
            } else {
                return null;
            }
        }
    }

    private DecodedTextureBuffer dequeueTextureBuffer(int i10) {
        if (this.useSurface) {
            DecodedOutputBuffer dequeueOutputBuffer = dequeueOutputBuffer(i10);
            if (dequeueOutputBuffer != null) {
                this.dequeuedSurfaceOutputBuffers.offer(dequeueOutputBuffer);
            }
            MaybeRenderDecodedTextureBuffer();
            DecodedTextureBuffer dequeueTextureBuffer = this.textureListener.dequeueTextureBuffer();
            if (dequeueTextureBuffer != null) {
                MaybeRenderDecodedTextureBuffer();
                return dequeueTextureBuffer;
            } else if (this.dequeuedSurfaceOutputBuffers.size() < Math.min(3, this.outputBuffers.length)) {
                return null;
            } else {
                this.droppedFrames++;
                DecodedOutputBuffer poll = this.dequeuedSurfaceOutputBuffers.poll();
                this.mediaCodec.releaseOutputBuffer(poll.index, false);
                return new DecodedTextureBuffer((float[]) null, poll.presentationTimeStampMs, poll.timeStamp, poll.ntpTimeStampMs, poll.decodeTimeMs, SystemClock.elapsedRealtime() - poll.endDecodeTimeMs, (VideoFrame.TextureBuffer) null, poll.bufferedFrames);
            }
        } else {
            throw new IllegalStateException("dequeueTexture() called for byte buffer decoding.");
        }
    }

    public static void disableH264HwCodec() {
        Logging.w(TAG, "H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/avc");
    }

    public static void disableH265HwCodec() {
        Logging.w(TAG, "H.265 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/hevc");
    }

    public static void disableVp8HwCodec() {
        Logging.w(TAG, "VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        Logging.w(TAG, "VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0070, code lost:
        if (r4.startsWith("OMX.google.") != false) goto L_0x0084;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x014d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static io.agora.rtc.video.MediaCodecVideoDecoder.DecoderProperties findDecoder(java.lang.String r13, java.lang.String[] r14) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Trying to find HW decoder for mime "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "MediaCodecVideoDecoder"
            io.agora.rtc.internal.Logging.i(r1, r0)
            r0 = 0
            r2 = 0
        L_0x0018:
            int r3 = android.media.MediaCodecList.getCodecCount()
            r4 = 0
            if (r2 >= r3) goto L_0x0151
            android.media.MediaCodecInfo r3 = android.media.MediaCodecList.getCodecInfoAt(r2)     // Catch:{ IllegalArgumentException -> 0x0024 }
            goto L_0x002b
        L_0x0024:
            r3 = move-exception
            java.lang.String r5 = "Cannot retrieve decoder codec info"
            io.agora.rtc.internal.Logging.e(r1, r5, r3)
            r3 = r4
        L_0x002b:
            if (r3 == 0) goto L_0x014d
            boolean r5 = r3.isEncoder()
            if (r5 == 0) goto L_0x0035
            goto L_0x014d
        L_0x0035:
            java.lang.String[] r5 = r3.getSupportedTypes()
            int r6 = r5.length
            r7 = 0
        L_0x003b:
            if (r7 >= r6) goto L_0x004d
            r8 = r5[r7]
            boolean r8 = r8.equals(r13)
            if (r8 == 0) goto L_0x004a
            java.lang.String r4 = r3.getName()
            goto L_0x004d
        L_0x004a:
            int r7 = r7 + 1
            goto L_0x003b
        L_0x004d:
            if (r4 != 0) goto L_0x0051
            goto L_0x014d
        L_0x0051:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "Found candidate decoder: "
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            io.agora.rtc.internal.Logging.i(r1, r5)
            boolean r5 = preferGoogleSoftwareDecoder
            r6 = 1
            if (r5 == 0) goto L_0x0073
            java.lang.String r5 = "OMX.google."
            boolean r5 = r4.startsWith(r5)
            if (r5 == 0) goto L_0x0083
            goto L_0x0084
        L_0x0073:
            int r5 = r14.length
            r7 = 0
        L_0x0075:
            if (r7 >= r5) goto L_0x0083
            r8 = r14[r7]
            boolean r8 = r4.startsWith(r8)
            if (r8 == 0) goto L_0x0080
            goto L_0x0084
        L_0x0080:
            int r7 = r7 + 1
            goto L_0x0075
        L_0x0083:
            r6 = 0
        L_0x0084:
            if (r6 != 0) goto L_0x0088
            goto L_0x014d
        L_0x0088:
            android.media.MediaCodecInfo$CodecCapabilities r3 = r3.getCapabilitiesForType(r13)
            int[] r5 = r3.colorFormats
            int r6 = r5.length
            r7 = 0
        L_0x0090:
            if (r7 >= r6) goto L_0x00af
            r8 = r5[r7]
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r10 = "   Color: 0x"
            r9.append(r10)
            java.lang.String r8 = java.lang.Integer.toHexString(r8)
            r9.append(r8)
            java.lang.String r8 = r9.toString()
            io.agora.rtc.internal.Logging.d(r1, r8)
            int r7 = r7 + 1
            goto L_0x0090
        L_0x00af:
            java.lang.String r5 = "OMX.rk."
            boolean r5 = r4.startsWith(r5)
            if (r5 == 0) goto L_0x00bf
            io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties r13 = new io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties
            r14 = 21
            r13.<init>(r4, r14)
            return r13
        L_0x00bf:
            java.util.List<java.lang.Integer> r5 = supportedColorList
            java.util.Iterator r5 = r5.iterator()
        L_0x00c5:
            boolean r6 = r5.hasNext()
            java.lang.String r7 = ". Color: 0x"
            java.lang.String r8 = "Found target decoder "
            if (r6 == 0) goto L_0x0108
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int[] r9 = r3.colorFormats
            int r10 = r9.length
            r11 = 0
        L_0x00dd:
            if (r11 >= r10) goto L_0x00c5
            r12 = r9[r11]
            if (r12 != r6) goto L_0x0105
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r8)
            r13.append(r4)
            r13.append(r7)
            java.lang.String r14 = java.lang.Integer.toHexString(r12)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            io.agora.rtc.internal.Logging.i(r1, r13)
            io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties r13 = new io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties
            r13.<init>(r4, r12)
            return r13
        L_0x0105:
            int r11 = r11 + 1
            goto L_0x00dd
        L_0x0108:
            java.util.List<java.lang.Integer> r5 = supportedColorListAddOn
            java.util.Iterator r5 = r5.iterator()
        L_0x010e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x014d
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            int[] r9 = r3.colorFormats
            int r10 = r9.length
            r11 = 0
        L_0x0122:
            if (r11 >= r10) goto L_0x010e
            r12 = r9[r11]
            if (r12 != r6) goto L_0x014a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            r13.append(r8)
            r13.append(r4)
            r13.append(r7)
            java.lang.String r14 = java.lang.Integer.toHexString(r12)
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            io.agora.rtc.internal.Logging.d(r1, r13)
            io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties r13 = new io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties
            r13.<init>(r4, r12)
            return r13
        L_0x014a:
            int r11 = r11 + 1
            goto L_0x0122
        L_0x014d:
            int r2 = r2 + 1
            goto L_0x0018
        L_0x0151:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r0 = "No HW decoder found for mime "
            r14.append(r0)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            io.agora.rtc.internal.Logging.i(r1, r13)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.MediaCodecVideoDecoder.findDecoder(java.lang.String, java.lang.String[]):io.agora.rtc.video.MediaCodecVideoDecoder$DecoderProperties");
    }

    /* access modifiers changed from: private */
    public int getBufferColorFormat(int i10) {
        if (i10 < 0 || this.colorFormat != 2135033992) {
            return 0;
        }
        int integer = this.mediaCodec.getOutputFormat(i10).getInteger("color-format");
        if (!this.isOMXHisi || integer != 47) {
            return integer;
        }
        return 17;
    }

    private void getDecoderProperties(int i10) {
        MediaCodecInfo mediaCodecInfo;
        String[] strArr = {"video/x-vnd.on2.vp8", "video/x-vnd.on2.vp9", "video/avc", "video/hevc"};
        this.supportCodecs = 0;
        String str = null;
        for (int i11 = 0; i11 < MediaCodecList.getCodecCount(); i11++) {
            try {
                mediaCodecInfo = MediaCodecList.getCodecInfoAt(i11);
            } catch (IllegalArgumentException e10) {
                Logging.e(TAG, "Cannot retrieve decoder codec info", e10);
                mediaCodecInfo = null;
            }
            if (mediaCodecInfo != null && !mediaCodecInfo.isEncoder()) {
                for (String str2 : mediaCodecInfo.getSupportedTypes()) {
                    if (str2.equals("video/x-vnd.on2.vp8")) {
                        this.supportCodecs |= 1;
                    } else if (str2.equals("video/avc")) {
                        this.supportCodecs |= 2;
                    } else if (str2.equals("video/hevc")) {
                        this.supportCodecs |= 4;
                    }
                    if (str == null && str2.equals(strArr[i10])) {
                        str = mediaCodecInfo.getName();
                        this.codecName = str;
                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfo.getCapabilitiesForType(strArr[i10]);
                        if (Build.VERSION.SDK_INT >= 23) {
                            this.supportInstances = capabilitiesForType.getMaxSupportedInstances();
                        }
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public DecodedOutputBuffer handleOutputBufferAvailable(int i10, ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, int i11) {
        long j10;
        MediaCodec.BufferInfo bufferInfo2 = bufferInfo;
        TimeStamps poll = this.decodeStartTimeMsQueue.poll();
        if (poll == null) {
            Logging.e(TAG, "decodeStartTimeMs empty, dropping decoded output");
            return null;
        }
        this.hasDecodedFirstFrame = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - poll.decodeStartTimeMs;
        if (elapsedRealtime > 2000) {
            Logging.w(TAG, "Very high decode time: " + elapsedRealtime + "ms.");
            j10 = 2000;
        } else {
            j10 = elapsedRealtime;
        }
        return new DecodedOutputBuffer(i10, byteBuffer, bufferInfo2.offset, bufferInfo2.size, i11, TimeUnit.MICROSECONDS.toMillis(bufferInfo2.presentationTimeUs), poll.timeStamp, poll.ntpTimeStamp, j10, SystemClock.elapsedRealtime(), (long) this.decodeStartTimeMsQueue.size());
    }

    /* access modifiers changed from: private */
    public void handleOutputFormatChanged(MediaFormat mediaFormat) {
        Logging.i(TAG, "Decoder format changed: " + mediaFormat.toString());
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        if (this.hasDecodedFirstFrame && !(integer == this.width && integer2 == this.height)) {
            Logging.w(TAG, "Decoder format changed. Configured " + this.width + StyleConstants.SpecialSymbols.WILD_CARD + this.height + ". New " + integer + StyleConstants.SpecialSymbols.WILD_CARD + integer2);
        }
        this.width = mediaFormat.getInteger("width");
        this.height = mediaFormat.getInteger("height");
        if (mediaFormat.containsKey("stride")) {
            this.stride = mediaFormat.getInteger("stride");
        }
        if (mediaFormat.containsKey("slice-height")) {
            this.sliceHeight = mediaFormat.getInteger("slice-height");
        }
        if (!mediaFormat.containsKey("crop-left") || !mediaFormat.containsKey("crop-right")) {
            this.cropWidth = this.width;
        } else {
            this.cropWidth = (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1;
        }
        if (!mediaFormat.containsKey("crop-bottom") || !mediaFormat.containsKey("crop-top")) {
            this.cropHeight = this.height;
        } else {
            this.cropHeight = (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1;
        }
        Logging.i(TAG, "Frame stride and slice height: " + this.stride + " x " + this.sliceHeight);
        Logging.i(TAG, "Crop width and height: " + this.cropWidth + " x " + this.cropHeight);
        this.stride = Math.max(this.width, this.stride);
        this.sliceHeight = Math.max(this.height, this.sliceHeight);
    }

    @SuppressLint({"NewApi"})
    private boolean initDecode(int i10, int i11, int i12, SurfaceTextureHelper surfaceTextureHelper2, boolean z10, Looper looper, long j10, boolean z11, EglBase.Context context, String str) {
        String str2;
        String[] strArr;
        Looper looper2;
        String str3;
        int i13 = i11;
        int i14 = i12;
        SurfaceTextureHelper surfaceTextureHelper3 = surfaceTextureHelper2;
        boolean z12 = z10;
        long j11 = j10;
        boolean z13 = z11;
        if (this.mediaCodecThread != null) {
            throw new RuntimeException("initDecode: Forgot to release()?");
        } else if (currentInstances.get() >= this.supportInstances) {
            return false;
        } else {
            currentInstances.incrementAndGet();
            if (z13) {
                if (surfaceTextureHelper3 == null) {
                    this.surfaceTextureHelper = SurfaceTextureHelper.create("ahwdectex", context, 16);
                } else {
                    this.surfaceTextureHelper = surfaceTextureHelper3;
                }
                if (this.surfaceTextureHelper == null) {
                    Logging.e(TAG, "failed to init decoder for surface output");
                    return false;
                }
            }
            this.useSurface = z13;
            VideoCodecType videoCodecType = VideoCodecType.values()[i10];
            if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP8) {
                strArr = supportedVp8HwCodecPrefixes;
                str2 = "video/x-vnd.on2.vp8";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_VP9) {
                strArr = supportedVp9HwCodecPrefixes;
                str2 = "video/x-vnd.on2.vp9";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H264) {
                strArr = supportedH264HwCodecPrefixes;
                str2 = "video/avc";
            } else if (videoCodecType == VideoCodecType.VIDEO_CODEC_H265) {
                strArr = supportedH265HwCodecPrefixes;
                str2 = "video/hevc";
            } else {
                throw new RuntimeException("initDecode: Non-supported codec " + videoCodecType);
            }
            DecoderProperties findDecoder = findDecoder(str2, strArr);
            if (findDecoder != null) {
                Logging.i(TAG, "Java initDecode: " + videoCodecType + " : " + i13 + " x " + i14 + ". Color: 0x" + Integer.toHexString(findDecoder.colorFormat) + ". Use Surface: " + z13 + ". Use async mode: " + z12 + ". nativeHandle: " + j11);
                runningInstance = this;
                this.mediaCodecThread = Thread.currentThread();
                try {
                    this.width = i13;
                    this.height = i14;
                    this.stride = i13;
                    this.sliceHeight = i14;
                    this.cropWidth = i13;
                    this.cropHeight = i14;
                    String str4 = findDecoder.codecName;
                    if (str4 == null || (str3 = Build.HARDWARE) == null || !str4.startsWith("OMX.hisi.") || !str3.startsWith("bigfish")) {
                        this.isOMXHisi = false;
                    } else {
                        this.isOMXHisi = true;
                        Logging.d(TAG, " bigfish isOMXHisi: " + this.isOMXHisi);
                    }
                    MediaFormat createVideoFormat = MediaFormat.createVideoFormat(str2, i13, i14);
                    if (!z13) {
                        createVideoFormat.setInteger("color-format", findDecoder.colorFormat);
                    }
                    if (!TextUtils.isEmpty(str)) {
                        applyCustomConfig(createVideoFormat, new String(Base64.decode(str, 0)));
                    }
                    Logging.d(TAG, "Format: " + createVideoFormat);
                    MediaCodec createByCodecName = MediaCodecVideoEncoder.createByCodecName(findDecoder.codecName);
                    this.mediaCodec = createByCodecName;
                    if (createByCodecName == null) {
                        Logging.e(TAG, "Can not create media decoder");
                        return false;
                    }
                    this.nativeHandle = j11;
                    this.useAsyncMode = z12;
                    if (z12) {
                        this.decoderCallback = new MediaCodecDecoderCallback();
                        if (looper == null) {
                            HandlerThread handlerThread = new HandlerThread("decoderAsyncHandler");
                            this.asyncHandlerThread = handlerThread;
                            handlerThread.start();
                            looper2 = this.asyncHandlerThread.getLooper();
                        } else {
                            looper2 = looper;
                        }
                        this.mediaCodec.setCallback(this.decoderCallback, new Handler(looper2));
                    }
                    if (z13) {
                        this.textureListener = new TextureListener(this.surfaceTextureHelper, this.decoderCallback);
                        this.surface = new Surface(this.surfaceTextureHelper.getSurfaceTexture());
                    }
                    this.mediaCodec.configure(createVideoFormat, this.surface, (MediaCrypto) null, 0);
                    this.mediaCodec.start();
                    Logging.d(TAG, "MediaCodec started");
                    this.colorFormat = findDecoder.colorFormat;
                    if (!z12) {
                        this.outputBuffers = this.mediaCodec.getOutputBuffers();
                        this.inputBuffers = this.mediaCodec.getInputBuffers();
                        Logging.i(TAG, "Input buffers: " + this.inputBuffers.length + ". Output buffers: " + this.outputBuffers.length);
                    }
                    this.decodeStartTimeMsQueue.clear();
                    this.hasDecodedFirstFrame = false;
                    this.dequeuedSurfaceOutputBuffers.clear();
                    this.droppedFrames = 0;
                    return true;
                } catch (IllegalStateException e10) {
                    Logging.e(TAG, "initDecode failed", e10);
                    return false;
                }
            } else {
                throw new RuntimeException("Cannot find HW decoder for " + videoCodecType);
            }
        }
    }

    public static boolean isAsyncModeSupported() {
        return Build.VERSION.SDK_INT >= 23;
    }

    public static boolean isH264HwSupported() {
        if (hwDecoderDisabledTypes.contains("video/avc") || findDecoder("video/avc", supportedH264HwCodecPrefixes) == null) {
            return false;
        }
        return true;
    }

    public static boolean isH265HwSupported() {
        if (hwDecoderDisabledTypes.contains("video/hevc") || findDecoder("video/hevc", supportedH265HwCodecPrefixes) == null) {
            return false;
        }
        return true;
    }

    public static boolean isVp8HwSupported() {
        if (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findDecoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes) == null) {
            return false;
        }
        return true;
    }

    public static boolean isVp9HwSupported() {
        if (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findDecoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes) == null) {
            return false;
        }
        return true;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (mediaCodecVideoDecoder != null && (thread = mediaCodecVideoDecoder.mediaCodecThread) != null) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                Logging.d(TAG, "MediaCodecVideoDecoder stacks trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Logging.d(TAG, stackTraceElement.toString());
                }
            }
        }
    }

    private boolean queueInputBuffer(int i10, int i11, long j10, long j11, long j12) {
        try {
            this.decodeStartTimeMsQueue.add(new TimeStamps(SystemClock.elapsedRealtime(), j11, j12));
            if (!this.useAsyncMode) {
                this.inputBuffers[i10].position(0);
                int i12 = i11;
                this.inputBuffers[i10].limit(i11);
            } else {
                int i13 = i11;
            }
            this.mediaCodec.queueInputBuffer(i10, 0, i11, j10, 0);
            return true;
        } catch (IllegalStateException e10) {
            Logging.e(TAG, "decode failed", e10);
            return false;
        }
    }

    @SuppressLint({"NewApi"})
    private void release() {
        Logging.i(TAG, "Java releaseDecoder. Total number of dropped frames: " + this.droppedFrames);
        if (this.useAsyncMode) {
            HandlerThread handlerThread = this.asyncHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.asyncHandlerThread = null;
            }
            synchronized (this.decoderCallback) {
                this.decoderCallback.isObsolete = true;
            }
            this.decoderCallback = null;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final MediaCodec mediaCodec2 = this.mediaCodec;
        new Thread(new Runnable() {
            public void run() {
                try {
                    Logging.i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread");
                    mediaCodec2.stop();
                    mediaCodec2.release();
                    Logging.i(MediaCodecVideoDecoder.TAG, "Java releaseDecoder on release thread done");
                } catch (Exception e10) {
                    Logging.e(MediaCodecVideoDecoder.TAG, "Media decoder release failed", e10);
                }
                countDownLatch.countDown();
            }
        }).start();
        if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000)) {
            Logging.e(TAG, "Media decoder release timeout");
            codecErrors++;
            if (errorCallback != null) {
                Logging.e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
            }
        }
        this.mediaCodec = null;
        this.mediaCodecThread = null;
        runningInstance = null;
        currentInstances.decrementAndGet();
        if (this.useSurface) {
            this.surface.release();
            this.surface = null;
            this.textureListener.release();
            this.surfaceTextureHelper.dispose();
            this.surfaceTextureHelper = null;
        }
        Logging.d(TAG, "Java releaseDecoder done");
    }

    private void reset(int i10, int i11) {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            throw new RuntimeException("Incorrect reset call for non-initialized decoder.");
        }
        Logging.i(TAG, "Java reset: " + i10 + " x " + i11);
        if (this.useAsyncMode) {
            this.mediaCodec.flush();
            synchronized (this.decoderCallback.availableInputIndexes) {
                this.decoderCallback.availableInputIndexes.clear();
            }
            this.mediaCodec.start();
            Logging.d(TAG, "MediaCodec restarted");
        } else {
            this.mediaCodec.flush();
        }
        this.width = i10;
        this.height = i11;
        this.decodeStartTimeMsQueue.clear();
        this.dequeuedSurfaceOutputBuffers.clear();
        this.hasDecodedFirstFrame = false;
        this.droppedFrames = 0;
    }

    private void returnDecodedOutputBuffer(int i10) throws IllegalStateException, MediaCodec.CodecException {
        if (!this.useSurface) {
            this.mediaCodec.releaseOutputBuffer(i10, false);
            return;
        }
        throw new IllegalStateException("returnDecodedOutputBuffer() called for surface decoding.");
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }
}
