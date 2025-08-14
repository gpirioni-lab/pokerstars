package com.google.android.exoplayer2.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.audio.i0;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.DebugViewProvider;
import com.google.android.exoplayer2.util.Effect;
import com.google.android.exoplayer2.util.FrameInfo;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Size;
import com.google.android.exoplayer2.util.SurfaceInfo;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.VideoFrameProcessingException;
import com.google.android.exoplayer2.util.VideoFrameProcessor;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.gms.common.Scopes;
import com.google.common.collect.ImmutableList;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.firebase.messaging.Constants;
import com.urbanairship.remotedata.RemoteData;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

@Deprecated
public class MediaCodecVideoRenderer extends MediaCodecRenderer {
    private static final int HEVC_MAX_INPUT_SIZE_THRESHOLD = 2097152;
    private static final float INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR = 1.5f;
    private static final String KEY_CROP_BOTTOM = "crop-bottom";
    private static final String KEY_CROP_LEFT = "crop-left";
    private static final String KEY_CROP_RIGHT = "crop-right";
    private static final String KEY_CROP_TOP = "crop-top";
    private static final int[] STANDARD_LONG_EDGE_VIDEO_PX = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static final String TAG = "MediaCodecVideoRenderer";
    private static final long TUNNELING_EOS_PRESENTATION_TIME_US = Long.MAX_VALUE;
    private static boolean deviceNeedsSetOutputSurfaceWorkaround;
    private static boolean evaluatedDeviceNeedsSetOutputSurfaceWorkaround;
    private final long allowedJoiningTimeMs;
    private int buffersInCodecCount;
    private boolean codecHandlesHdr10PlusOutOfBandMetadata;
    private CodecMaxValues codecMaxValues;
    private boolean codecNeedsSetOutputSurfaceWorkaround;
    private int consecutiveDroppedFrameCount;
    /* access modifiers changed from: private */
    public final Context context;
    private VideoSize decodedVideoSize;
    private final boolean deviceNeedsNoPostProcessWorkaround;
    @Nullable
    private Surface displaySurface;
    private long droppedFrameAccumulationStartTimeMs;
    private int droppedFrames;
    private final VideoRendererEventListener.EventDispatcher eventDispatcher;
    @Nullable
    private VideoFrameMetadataListener frameMetadataListener;
    private final VideoFrameReleaseHelper frameReleaseHelper;
    private boolean haveReportedFirstFrameRenderedForCurrentSurface;
    /* access modifiers changed from: private */
    public long initialPositionUs;
    private long joiningDeadlineMs;
    private long lastBufferPresentationTimeUs;
    private long lastFrameReleaseTimeNs;
    /* access modifiers changed from: private */
    public long lastRenderRealtimeUs;
    private final int maxDroppedFramesToNotify;
    private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
    @Nullable
    private PlaceholderSurface placeholderSurface;
    private boolean renderedFirstFrameAfterEnable;
    private boolean renderedFirstFrameAfterReset;
    @Nullable
    private VideoSize reportedVideoSize;
    private int scalingMode;
    private long totalVideoFrameProcessingOffsetUs;
    private boolean tunneling;
    private int tunnelingAudioSessionId;
    @Nullable
    OnFrameRenderedListenerV23 tunnelingOnFrameRenderedListener;
    private int videoFrameProcessingOffsetCount;
    private final VideoFrameProcessorManager videoFrameProcessorManager;

    @RequiresApi
    private static final class Api26 {
        private Api26() {
        }

        public static boolean doesDisplaySupportDolbyVision(Context context) {
            Display display;
            DisplayManager displayManager = (DisplayManager) context.getSystemService(Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION);
            if (displayManager != null) {
                display = displayManager.getDisplay(0);
            } else {
                display = null;
            }
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i10 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i10 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    protected static final class CodecMaxValues {
        public final int height;
        public final int inputSize;
        public final int width;

        public CodecMaxValues(int i10, int i11, int i12) {
            this.width = i10;
            this.height = i11;
            this.inputSize = i12;
        }
    }

    @RequiresApi
    private final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {
        private static final int HANDLE_FRAME_RENDERED = 0;
        private final Handler handler;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler createHandlerForCurrentLooper = Util.createHandlerForCurrentLooper(this);
            this.handler = createHandlerForCurrentLooper;
            mediaCodecAdapter.setOnFrameRenderedListener(this, createHandlerForCurrentLooper);
        }

        private void handleFrameRendered(long j10) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this == mediaCodecVideoRenderer.tunnelingOnFrameRenderedListener && mediaCodecVideoRenderer.getCodec() != null) {
                if (j10 == Long.MAX_VALUE) {
                    MediaCodecVideoRenderer.this.onProcessedTunneledEndOfStream();
                    return;
                }
                try {
                    MediaCodecVideoRenderer.this.onProcessedTunneledBuffer(j10);
                } catch (ExoPlaybackException e10) {
                    MediaCodecVideoRenderer.this.setPendingPlaybackException(e10);
                }
            }
        }

        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            handleFrameRendered(Util.toLong(message.arg1, message.arg2));
            return true;
        }

        public void onFrameRendered(MediaCodecAdapter mediaCodecAdapter, long j10, long j11) {
            if (Util.SDK_INT < 30) {
                this.handler.sendMessageAtFrontOfQueue(Message.obtain(this.handler, 0, (int) (j10 >> 32), (int) j10));
                return;
            }
            handleFrameRendered(j10);
        }
    }

    private static final class VideoFrameProcessorManager {
        private static final long EARLY_THRESHOLD_US = 50000;
        private boolean canEnableFrameProcessing = true;
        private Pair<Long, Format> currentFrameFormat;
        @Nullable
        private Pair<Surface, Size> currentSurfaceAndSize;
        private final VideoFrameReleaseHelper frameReleaseHelper;
        private Handler handler;
        private long initialStreamOffsetUs = C.TIME_UNSET;
        /* access modifiers changed from: private */
        @Nullable
        public Format inputFormat;
        /* access modifiers changed from: private */
        public long lastCodecBufferPresentationTimestampUs = C.TIME_UNSET;
        private final ArrayDeque<Pair<Long, Format>> pendingFrameFormats = new ArrayDeque<>();
        /* access modifiers changed from: private */
        public boolean pendingOutputSizeChange;
        /* access modifiers changed from: private */
        public long pendingOutputSizeChangeNotificationTimeUs = C.TIME_UNSET;
        /* access modifiers changed from: private */
        public VideoSize processedFrameSize = VideoSize.UNKNOWN;
        /* access modifiers changed from: private */
        public final ArrayDeque<Long> processedFramesTimestampsUs = new ArrayDeque<>();
        /* access modifiers changed from: private */
        public boolean processedLastFrame;
        /* access modifiers changed from: private */
        public boolean registeredLastFrame;
        private boolean releasedLastFrame;
        /* access modifiers changed from: private */
        public final MediaCodecVideoRenderer renderer;
        @Nullable
        private CopyOnWriteArrayList<Effect> videoEffects;
        @Nullable
        private VideoFrameProcessor videoFrameProcessor;
        private int videoFrameProcessorMaxPendingFrameCount = -1;

        private static final class VideoFrameProcessorAccessor {
            private static Method buildScaleAndRotateTransformationMethod;
            private static Method buildVideoFrameProcessorFactoryMethod;
            private static Constructor<?> scaleAndRotateTransformationBuilderConstructor;
            private static Method setRotationMethod;
            private static Constructor<?> videoFrameProcessorFactoryBuilderConstructor;

            private VideoFrameProcessorAccessor() {
            }

            public static Effect createRotationEffect(float f10) throws Exception {
                prepare();
                Object newInstance = scaleAndRotateTransformationBuilderConstructor.newInstance(new Object[0]);
                setRotationMethod.invoke(newInstance, new Object[]{Float.valueOf(f10)});
                return (Effect) Assertions.checkNotNull(buildScaleAndRotateTransformationMethod.invoke(newInstance, new Object[0]));
            }

            public static VideoFrameProcessor.Factory getFrameProcessorFactory() throws Exception {
                prepare();
                return (VideoFrameProcessor.Factory) Assertions.checkNotNull(buildVideoFrameProcessorFactoryMethod.invoke(videoFrameProcessorFactoryBuilderConstructor.newInstance(new Object[0]), new Object[0]));
            }

            private static void prepare() throws Exception {
                if (scaleAndRotateTransformationBuilderConstructor == null || setRotationMethod == null || buildScaleAndRotateTransformationMethod == null) {
                    Class<?> cls = Class.forName("com.google.android.exoplayer2.effect.ScaleAndRotateTransformation$Builder");
                    scaleAndRotateTransformationBuilderConstructor = cls.getConstructor(new Class[0]);
                    setRotationMethod = cls.getMethod("setRotationDegrees", new Class[]{Float.TYPE});
                    buildScaleAndRotateTransformationMethod = cls.getMethod("build", new Class[0]);
                }
                if (videoFrameProcessorFactoryBuilderConstructor == null || buildVideoFrameProcessorFactoryMethod == null) {
                    Class<?> cls2 = Class.forName("com.google.android.exoplayer2.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    videoFrameProcessorFactoryBuilderConstructor = cls2.getConstructor(new Class[0]);
                    buildVideoFrameProcessorFactoryMethod = cls2.getMethod("build", new Class[0]);
                }
            }
        }

        public VideoFrameProcessorManager(VideoFrameReleaseHelper videoFrameReleaseHelper, MediaCodecVideoRenderer mediaCodecVideoRenderer) {
            this.frameReleaseHelper = videoFrameReleaseHelper;
            this.renderer = mediaCodecVideoRenderer;
        }

        private void releaseProcessedFrameInternal(long j10, boolean z10) {
            Assertions.checkStateNotNull(this.videoFrameProcessor);
            this.videoFrameProcessor.renderOutputFrame(j10);
            this.processedFramesTimestampsUs.remove();
            long unused = this.renderer.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
            if (j10 != -2) {
                this.renderer.maybeNotifyRenderedFirstFrame();
            }
            if (z10) {
                this.releasedLastFrame = true;
            }
        }

        public MediaFormat amendMediaFormatKeys(MediaFormat mediaFormat) {
            if (Util.SDK_INT >= 29 && this.renderer.context.getApplicationContext().getApplicationInfo().targetSdkVersion >= 29) {
                mediaFormat.setInteger("allow-frame-drop", 0);
            }
            return mediaFormat;
        }

        public void clearOutputSurfaceInfo() {
            ((VideoFrameProcessor) Assertions.checkNotNull(this.videoFrameProcessor)).setOutputSurfaceInfo((SurfaceInfo) null);
            this.currentSurfaceAndSize = null;
        }

        public void flush() {
            Assertions.checkStateNotNull(this.videoFrameProcessor);
            this.videoFrameProcessor.flush();
            this.processedFramesTimestampsUs.clear();
            this.handler.removeCallbacksAndMessages((Object) null);
            if (this.registeredLastFrame) {
                this.registeredLastFrame = false;
                this.processedLastFrame = false;
                this.releasedLastFrame = false;
            }
        }

        public long getCorrectedFramePresentationTimeUs(long j10, long j11) {
            boolean z10;
            if (this.initialStreamOffsetUs != C.TIME_UNSET) {
                z10 = true;
            } else {
                z10 = false;
            }
            Assertions.checkState(z10);
            return (j10 + j11) - this.initialStreamOffsetUs;
        }

        public Surface getInputSurface() {
            return ((VideoFrameProcessor) Assertions.checkNotNull(this.videoFrameProcessor)).getInputSurface();
        }

        public boolean isEnabled() {
            return this.videoFrameProcessor != null;
        }

        public boolean isReady() {
            Pair<Surface, Size> pair = this.currentSurfaceAndSize;
            return pair == null || !((Size) pair.second).equals(Size.UNKNOWN);
        }

        @CanIgnoreReturnValue
        public boolean maybeEnable(final Format format, long j10) throws ExoPlaybackException {
            int i10;
            Assertions.checkState(!isEnabled());
            if (!this.canEnableFrameProcessing) {
                return false;
            }
            if (this.videoEffects == null) {
                this.canEnableFrameProcessing = false;
                return false;
            }
            this.handler = Util.createHandlerForCurrentLooper();
            Pair<ColorInfo, ColorInfo> experimentalGetVideoFrameProcessorColorConfiguration = this.renderer.experimentalGetVideoFrameProcessorColorConfiguration(format.colorInfo);
            try {
                if (!MediaCodecVideoRenderer.codecAppliesRotation() && (i10 = format.rotationDegrees) != 0) {
                    this.videoEffects.add(0, VideoFrameProcessorAccessor.createRotationEffect((float) i10));
                }
                Handler handler2 = this.handler;
                Objects.requireNonNull(handler2);
                VideoFrameProcessor create = VideoFrameProcessorAccessor.getFrameProcessorFactory().create(this.renderer.context, (List) Assertions.checkNotNull(this.videoEffects), DebugViewProvider.NONE, (ColorInfo) experimentalGetVideoFrameProcessorColorConfiguration.first, (ColorInfo) experimentalGetVideoFrameProcessorColorConfiguration.second, false, new i0(handler2), new VideoFrameProcessor.Listener() {
                    public void onEnded() {
                        throw new IllegalStateException();
                    }

                    public void onError(VideoFrameProcessingException videoFrameProcessingException) {
                        VideoFrameProcessorManager.this.renderer.setPendingPlaybackException(VideoFrameProcessorManager.this.renderer.createRendererException(videoFrameProcessingException, format, PlaybackException.ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED));
                    }

                    public void onOutputFrameAvailableForRendering(long j10) {
                        boolean z10;
                        if (VideoFrameProcessorManager.this.registeredLastFrame) {
                            if (VideoFrameProcessorManager.this.lastCodecBufferPresentationTimestampUs != C.TIME_UNSET) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            Assertions.checkState(z10);
                        }
                        VideoFrameProcessorManager.this.processedFramesTimestampsUs.add(Long.valueOf(j10));
                        if (VideoFrameProcessorManager.this.registeredLastFrame && j10 >= VideoFrameProcessorManager.this.lastCodecBufferPresentationTimestampUs) {
                            boolean unused = VideoFrameProcessorManager.this.processedLastFrame = true;
                        }
                        if (VideoFrameProcessorManager.this.pendingOutputSizeChange) {
                            boolean unused2 = VideoFrameProcessorManager.this.pendingOutputSizeChange = false;
                            long unused3 = VideoFrameProcessorManager.this.pendingOutputSizeChangeNotificationTimeUs = j10;
                        }
                    }

                    public void onOutputSizeChanged(int i10, int i11) {
                        Assertions.checkStateNotNull(VideoFrameProcessorManager.this.inputFormat);
                        VideoSize unused = VideoFrameProcessorManager.this.processedFrameSize = new VideoSize(i10, i11, 0, 1.0f);
                        boolean unused2 = VideoFrameProcessorManager.this.pendingOutputSizeChange = true;
                    }
                });
                this.videoFrameProcessor = create;
                create.registerInputStream(1);
                this.initialStreamOffsetUs = j10;
                Pair<Surface, Size> pair = this.currentSurfaceAndSize;
                if (pair != null) {
                    Size size = (Size) pair.second;
                    this.videoFrameProcessor.setOutputSurfaceInfo(new SurfaceInfo((Surface) pair.first, size.getWidth(), size.getHeight()));
                }
                setInputFormat(format);
                return true;
            } catch (Exception e10) {
                throw this.renderer.createRendererException(e10, format, 7000);
            }
        }

        public boolean maybeRegisterFrame(Format format, long j10, boolean z10) {
            boolean z11;
            Assertions.checkStateNotNull(this.videoFrameProcessor);
            if (this.videoFrameProcessorMaxPendingFrameCount != -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            Assertions.checkState(z11);
            if (this.videoFrameProcessor.getPendingInputFrameCount() >= this.videoFrameProcessorMaxPendingFrameCount) {
                return false;
            }
            this.videoFrameProcessor.registerInputFrame();
            Pair<Long, Format> pair = this.currentFrameFormat;
            if (pair == null) {
                this.currentFrameFormat = Pair.create(Long.valueOf(j10), format);
            } else if (!Util.areEqual(format, pair.second)) {
                this.pendingFrameFormats.add(Pair.create(Long.valueOf(j10), format));
            }
            if (z10) {
                this.registeredLastFrame = true;
                this.lastCodecBufferPresentationTimestampUs = j10;
            }
            return true;
        }

        public void onCodecInitialized(String str) {
            this.videoFrameProcessorMaxPendingFrameCount = Util.getMaxPendingFramesCountForMediaCodecDecoders(this.renderer.context, str, false);
        }

        public void releaseProcessedFrames(long j10, long j11) {
            boolean z10;
            long j12 = j10;
            Assertions.checkStateNotNull(this.videoFrameProcessor);
            while (!this.processedFramesTimestampsUs.isEmpty()) {
                boolean z11 = false;
                if (this.renderer.getState() == 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                long longValue = ((Long) Assertions.checkNotNull(this.processedFramesTimestampsUs.peek())).longValue();
                long j13 = longValue + this.initialStreamOffsetUs;
                long j14 = j13;
                long access$1400 = this.renderer.calculateEarlyTimeUs(j10, j11, SystemClock.elapsedRealtime() * 1000, j13, z10);
                if (this.processedLastFrame && this.processedFramesTimestampsUs.size() == 1) {
                    z11 = true;
                }
                if (this.renderer.shouldForceRender(j12, access$1400)) {
                    releaseProcessedFrameInternal(-1, z11);
                    return;
                } else if (z10 && j12 != this.renderer.initialPositionUs && access$1400 <= EARLY_THRESHOLD_US) {
                    long j15 = j14;
                    this.frameReleaseHelper.onNextFrame(j15);
                    long adjustReleaseTime = this.frameReleaseHelper.adjustReleaseTime(System.nanoTime() + (access$1400 * 1000));
                    if (this.renderer.shouldDropOutputBuffer((adjustReleaseTime - System.nanoTime()) / 1000, j11, z11)) {
                        releaseProcessedFrameInternal(-2, z11);
                    } else {
                        if (!this.pendingFrameFormats.isEmpty() && j15 > ((Long) this.pendingFrameFormats.peek().first).longValue()) {
                            this.currentFrameFormat = this.pendingFrameFormats.remove();
                        }
                        long j16 = adjustReleaseTime;
                        this.renderer.notifyFrameMetadataListener(longValue, j16, (Format) this.currentFrameFormat.second);
                        if (this.pendingOutputSizeChangeNotificationTimeUs >= j15) {
                            this.pendingOutputSizeChangeNotificationTimeUs = C.TIME_UNSET;
                            this.renderer.maybeNotifyVideoSizeChanged(this.processedFrameSize);
                        }
                        releaseProcessedFrameInternal(j16, z11);
                    }
                } else {
                    return;
                }
            }
        }

        public boolean releasedLastFrame() {
            return this.releasedLastFrame;
        }

        public void reset() {
            ((VideoFrameProcessor) Assertions.checkNotNull(this.videoFrameProcessor)).release();
            this.videoFrameProcessor = null;
            Handler handler2 = this.handler;
            if (handler2 != null) {
                handler2.removeCallbacksAndMessages((Object) null);
            }
            CopyOnWriteArrayList<Effect> copyOnWriteArrayList = this.videoEffects;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            this.processedFramesTimestampsUs.clear();
            this.canEnableFrameProcessing = true;
        }

        public void setInputFormat(Format format) {
            ((VideoFrameProcessor) Assertions.checkNotNull(this.videoFrameProcessor)).setInputFrameInfo(new FrameInfo.Builder(format.width, format.height).setPixelWidthHeightRatio(format.pixelWidthHeightRatio).build());
            this.inputFormat = format;
            if (this.registeredLastFrame) {
                this.registeredLastFrame = false;
                this.processedLastFrame = false;
                this.releasedLastFrame = false;
            }
        }

        public void setOutputSurfaceInfo(Surface surface, Size size) {
            Pair<Surface, Size> pair = this.currentSurfaceAndSize;
            if (pair == null || !((Surface) pair.first).equals(surface) || !((Size) this.currentSurfaceAndSize.second).equals(size)) {
                this.currentSurfaceAndSize = Pair.create(surface, size);
                if (isEnabled()) {
                    ((VideoFrameProcessor) Assertions.checkNotNull(this.videoFrameProcessor)).setOutputSurfaceInfo(new SurfaceInfo(surface, size.getWidth(), size.getHeight()));
                }
            }
        }

        public void setVideoEffects(List<Effect> list) {
            CopyOnWriteArrayList<Effect> copyOnWriteArrayList = this.videoEffects;
            if (copyOnWriteArrayList == null) {
                this.videoEffects = new CopyOnWriteArrayList<>(list);
                return;
            }
            copyOnWriteArrayList.clear();
            this.videoEffects.addAll(list);
        }
    }

    public MediaCodecVideoRenderer(Context context2, MediaCodecSelector mediaCodecSelector) {
        this(context2, mediaCodecSelector, 0);
    }

    /* access modifiers changed from: private */
    public long calculateEarlyTimeUs(long j10, long j11, long j12, long j13, boolean z10) {
        long playbackSpeed = (long) (((double) (j13 - j10)) / ((double) getPlaybackSpeed()));
        return z10 ? playbackSpeed - (j12 - j11) : playbackSpeed;
    }

    private void clearRenderedFirstFrame() {
        MediaCodecAdapter codec;
        this.renderedFirstFrameAfterReset = false;
        if (Util.SDK_INT >= 23 && this.tunneling && (codec = getCodec()) != null) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23(codec);
        }
    }

    private void clearReportedVideoSize() {
        this.reportedVideoSize = null;
    }

    /* access modifiers changed from: private */
    public static boolean codecAppliesRotation() {
        return Util.SDK_INT >= 21;
    }

    @RequiresApi
    private static void configureTunnelingV21(MediaFormat mediaFormat, int i10) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i10);
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
        return "NVIDIA".equals(Util.MANUFACTURER);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:406:0x0723, code lost:
        if (r0.equals("ELUGA_Ray_X") == false) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:494:0x08ad, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
        /*
            int r0 = com.google.android.exoplayer2.util.Util.SDK_INT
            r1 = 28
            r2 = 7
            r3 = 6
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = -1
            r9 = 0
            r10 = 1
            if (r0 > r1) goto L_0x007a
            java.lang.String r11 = com.google.android.exoplayer2.util.Util.DEVICE
            r11.hashCode()
            int r12 = r11.hashCode()
            switch(r12) {
                case -1339091551: goto L_0x006b;
                case -1220081023: goto L_0x0060;
                case -1220066608: goto L_0x0055;
                case -1012436106: goto L_0x004a;
                case -760312546: goto L_0x003f;
                case -64886864: goto L_0x0034;
                case 3415681: goto L_0x0029;
                case 825323514: goto L_0x001e;
                default: goto L_0x001b;
            }
        L_0x001b:
            r11 = -1
            goto L_0x0075
        L_0x001e:
            java.lang.String r12 = "machuca"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0027
            goto L_0x001b
        L_0x0027:
            r11 = 7
            goto L_0x0075
        L_0x0029:
            java.lang.String r12 = "once"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0032
            goto L_0x001b
        L_0x0032:
            r11 = 6
            goto L_0x0075
        L_0x0034:
            java.lang.String r12 = "magnolia"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x003d
            goto L_0x001b
        L_0x003d:
            r11 = 5
            goto L_0x0075
        L_0x003f:
            java.lang.String r12 = "aquaman"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0048
            goto L_0x001b
        L_0x0048:
            r11 = 4
            goto L_0x0075
        L_0x004a:
            java.lang.String r12 = "oneday"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0053
            goto L_0x001b
        L_0x0053:
            r11 = 3
            goto L_0x0075
        L_0x0055:
            java.lang.String r12 = "dangalUHD"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x005e
            goto L_0x001b
        L_0x005e:
            r11 = 2
            goto L_0x0075
        L_0x0060:
            java.lang.String r12 = "dangalFHD"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0069
            goto L_0x001b
        L_0x0069:
            r11 = 1
            goto L_0x0075
        L_0x006b:
            java.lang.String r12 = "dangal"
            boolean r11 = r11.equals(r12)
            if (r11 != 0) goto L_0x0074
            goto L_0x001b
        L_0x0074:
            r11 = 0
        L_0x0075:
            switch(r11) {
                case 0: goto L_0x0079;
                case 1: goto L_0x0079;
                case 2: goto L_0x0079;
                case 3: goto L_0x0079;
                case 4: goto L_0x0079;
                case 5: goto L_0x0079;
                case 6: goto L_0x0079;
                case 7: goto L_0x0079;
                default: goto L_0x0078;
            }
        L_0x0078:
            goto L_0x007a
        L_0x0079:
            return r10
        L_0x007a:
            r11 = 27
            if (r0 > r11) goto L_0x0089
            java.lang.String r12 = com.google.android.exoplayer2.util.Util.DEVICE
            java.lang.String r13 = "HWEML"
            boolean r12 = r13.equals(r12)
            if (r12 == 0) goto L_0x0089
            return r10
        L_0x0089:
            java.lang.String r12 = com.google.android.exoplayer2.util.Util.MODEL
            r12.hashCode()
            int r13 = r12.hashCode()
            r14 = 8
            switch(r13) {
                case -349662828: goto L_0x00f4;
                case -321033677: goto L_0x00e9;
                case 2006354: goto L_0x00de;
                case 2006367: goto L_0x00d3;
                case 2006371: goto L_0x00c8;
                case 1785421873: goto L_0x00bd;
                case 1785421876: goto L_0x00b2;
                case 1798172390: goto L_0x00a7;
                case 2119412532: goto L_0x009a;
                default: goto L_0x0097;
            }
        L_0x0097:
            r13 = -1
            goto L_0x00fe
        L_0x009a:
            java.lang.String r13 = "AFTEUFF014"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00a3
            goto L_0x0097
        L_0x00a3:
            r13 = 8
            goto L_0x00fe
        L_0x00a7:
            java.lang.String r13 = "AFTSO001"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00b0
            goto L_0x0097
        L_0x00b0:
            r13 = 7
            goto L_0x00fe
        L_0x00b2:
            java.lang.String r13 = "AFTEU014"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00bb
            goto L_0x0097
        L_0x00bb:
            r13 = 6
            goto L_0x00fe
        L_0x00bd:
            java.lang.String r13 = "AFTEU011"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00c6
            goto L_0x0097
        L_0x00c6:
            r13 = 5
            goto L_0x00fe
        L_0x00c8:
            java.lang.String r13 = "AFTR"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00d1
            goto L_0x0097
        L_0x00d1:
            r13 = 4
            goto L_0x00fe
        L_0x00d3:
            java.lang.String r13 = "AFTN"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00dc
            goto L_0x0097
        L_0x00dc:
            r13 = 3
            goto L_0x00fe
        L_0x00de:
            java.lang.String r13 = "AFTA"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00e7
            goto L_0x0097
        L_0x00e7:
            r13 = 2
            goto L_0x00fe
        L_0x00e9:
            java.lang.String r13 = "AFTKMST12"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00f2
            goto L_0x0097
        L_0x00f2:
            r13 = 1
            goto L_0x00fe
        L_0x00f4:
            java.lang.String r13 = "AFTJMST12"
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x00fd
            goto L_0x0097
        L_0x00fd:
            r13 = 0
        L_0x00fe:
            switch(r13) {
                case 0: goto L_0x08af;
                case 1: goto L_0x08af;
                case 2: goto L_0x08af;
                case 3: goto L_0x08af;
                case 4: goto L_0x08af;
                case 5: goto L_0x08af;
                case 6: goto L_0x08af;
                case 7: goto L_0x08af;
                case 8: goto L_0x08af;
                default: goto L_0x0101;
            }
        L_0x0101:
            r13 = 26
            if (r0 > r13) goto L_0x08ae
            java.lang.String r0 = com.google.android.exoplayer2.util.Util.DEVICE
            r0.hashCode()
            int r15 = r0.hashCode()
            switch(r15) {
                case -2144781245: goto L_0x0893;
                case -2144781185: goto L_0x0887;
                case -2144781160: goto L_0x087b;
                case -2097309513: goto L_0x086f;
                case -2022874474: goto L_0x0863;
                case -1978993182: goto L_0x0857;
                case -1978990237: goto L_0x084b;
                case -1936688988: goto L_0x083f;
                case -1936688066: goto L_0x0831;
                case -1936688065: goto L_0x0823;
                case -1931988508: goto L_0x0815;
                case -1885099851: goto L_0x0807;
                case -1696512866: goto L_0x07f9;
                case -1680025915: goto L_0x07eb;
                case -1615810839: goto L_0x07dd;
                case -1600724499: goto L_0x07cf;
                case -1554255044: goto L_0x07c1;
                case -1481772737: goto L_0x07b3;
                case -1481772730: goto L_0x07a5;
                case -1481772729: goto L_0x0797;
                case -1320080169: goto L_0x0789;
                case -1217592143: goto L_0x077b;
                case -1180384755: goto L_0x076d;
                case -1139198265: goto L_0x075f;
                case -1052835013: goto L_0x0751;
                case -993250464: goto L_0x0743;
                case -993250458: goto L_0x0735;
                case -965403638: goto L_0x0727;
                case -958336948: goto L_0x071d;
                case -879245230: goto L_0x070f;
                case -842500323: goto L_0x0701;
                case -821392978: goto L_0x06f3;
                case -797483286: goto L_0x06e5;
                case -794946968: goto L_0x06d7;
                case -788334647: goto L_0x06c9;
                case -782144577: goto L_0x06bb;
                case -575125681: goto L_0x06ad;
                case -521118391: goto L_0x069f;
                case -430914369: goto L_0x0691;
                case -290434366: goto L_0x0683;
                case -282781963: goto L_0x0675;
                case -277133239: goto L_0x0667;
                case -173639913: goto L_0x0659;
                case -56598463: goto L_0x064b;
                case 2126: goto L_0x063d;
                case 2564: goto L_0x062f;
                case 2715: goto L_0x0621;
                case 2719: goto L_0x0613;
                case 3091: goto L_0x0605;
                case 3483: goto L_0x05f7;
                case 73405: goto L_0x05e9;
                case 75537: goto L_0x05db;
                case 75739: goto L_0x05cd;
                case 76779: goto L_0x05bf;
                case 78669: goto L_0x05b1;
                case 79305: goto L_0x05a3;
                case 80618: goto L_0x0595;
                case 88274: goto L_0x0587;
                case 98846: goto L_0x0579;
                case 98848: goto L_0x056b;
                case 99329: goto L_0x055d;
                case 101481: goto L_0x054f;
                case 1513190: goto L_0x0541;
                case 1514184: goto L_0x0533;
                case 1514185: goto L_0x0525;
                case 2133089: goto L_0x0517;
                case 2133091: goto L_0x0509;
                case 2133120: goto L_0x04fb;
                case 2133151: goto L_0x04ed;
                case 2133182: goto L_0x04df;
                case 2133184: goto L_0x04d1;
                case 2436959: goto L_0x04c3;
                case 2463773: goto L_0x04b5;
                case 2464648: goto L_0x04a7;
                case 2689555: goto L_0x0499;
                case 3154429: goto L_0x048b;
                case 3284551: goto L_0x047d;
                case 3351335: goto L_0x046f;
                case 3386211: goto L_0x0461;
                case 41325051: goto L_0x0453;
                case 51349633: goto L_0x0445;
                case 51350594: goto L_0x0437;
                case 55178625: goto L_0x0429;
                case 61542055: goto L_0x041b;
                case 65355429: goto L_0x040d;
                case 66214468: goto L_0x03ff;
                case 66214470: goto L_0x03f1;
                case 66214473: goto L_0x03e3;
                case 66215429: goto L_0x03d5;
                case 66215431: goto L_0x03c7;
                case 66215433: goto L_0x03b9;
                case 66216390: goto L_0x03ab;
                case 76402249: goto L_0x039d;
                case 76404105: goto L_0x038f;
                case 76404911: goto L_0x0381;
                case 80963634: goto L_0x0373;
                case 82882791: goto L_0x0365;
                case 98715550: goto L_0x0357;
                case 101370885: goto L_0x0349;
                case 102844228: goto L_0x033b;
                case 165221241: goto L_0x032d;
                case 182191441: goto L_0x031f;
                case 245388979: goto L_0x0311;
                case 287431619: goto L_0x0303;
                case 307593612: goto L_0x02f5;
                case 308517133: goto L_0x02e7;
                case 316215098: goto L_0x02d9;
                case 316215116: goto L_0x02cb;
                case 316246811: goto L_0x02bd;
                case 316246818: goto L_0x02af;
                case 407160593: goto L_0x02a1;
                case 507412548: goto L_0x0293;
                case 793982701: goto L_0x0285;
                case 794038622: goto L_0x0277;
                case 794040393: goto L_0x0269;
                case 835649806: goto L_0x025b;
                case 917340916: goto L_0x024d;
                case 958008161: goto L_0x023f;
                case 1060579533: goto L_0x0231;
                case 1150207623: goto L_0x0223;
                case 1176899427: goto L_0x0215;
                case 1280332038: goto L_0x0207;
                case 1306947716: goto L_0x01f9;
                case 1349174697: goto L_0x01eb;
                case 1522194893: goto L_0x01dd;
                case 1691543273: goto L_0x01cf;
                case 1691544261: goto L_0x01c1;
                case 1709443163: goto L_0x01b3;
                case 1865889110: goto L_0x01a5;
                case 1906253259: goto L_0x0197;
                case 1977196784: goto L_0x0189;
                case 2006372676: goto L_0x017c;
                case 2019281702: goto L_0x016f;
                case 2029784656: goto L_0x0162;
                case 2030379515: goto L_0x0155;
                case 2033393791: goto L_0x0148;
                case 2047190025: goto L_0x013b;
                case 2047252157: goto L_0x012e;
                case 2048319463: goto L_0x0121;
                case 2048855701: goto L_0x0114;
                default: goto L_0x0111;
            }
        L_0x0111:
            r1 = -1
            goto L_0x089e
        L_0x0114:
            java.lang.String r1 = "HWWAS-H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x011d
            goto L_0x0111
        L_0x011d:
            r1 = 139(0x8b, float:1.95E-43)
            goto L_0x089e
        L_0x0121:
            java.lang.String r1 = "HWVNS-H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x012a
            goto L_0x0111
        L_0x012a:
            r1 = 138(0x8a, float:1.93E-43)
            goto L_0x089e
        L_0x012e:
            java.lang.String r1 = "ELUGA_Prim"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0137
            goto L_0x0111
        L_0x0137:
            r1 = 137(0x89, float:1.92E-43)
            goto L_0x089e
        L_0x013b:
            java.lang.String r1 = "ELUGA_Note"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0144
            goto L_0x0111
        L_0x0144:
            r1 = 136(0x88, float:1.9E-43)
            goto L_0x089e
        L_0x0148:
            java.lang.String r1 = "ASUS_X00AD_2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0151
            goto L_0x0111
        L_0x0151:
            r1 = 135(0x87, float:1.89E-43)
            goto L_0x089e
        L_0x0155:
            java.lang.String r1 = "HWCAM-H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x015e
            goto L_0x0111
        L_0x015e:
            r1 = 134(0x86, float:1.88E-43)
            goto L_0x089e
        L_0x0162:
            java.lang.String r1 = "HWBLN-H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x016b
            goto L_0x0111
        L_0x016b:
            r1 = 133(0x85, float:1.86E-43)
            goto L_0x089e
        L_0x016f:
            java.lang.String r1 = "DM-01K"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0178
            goto L_0x0111
        L_0x0178:
            r1 = 132(0x84, float:1.85E-43)
            goto L_0x089e
        L_0x017c:
            java.lang.String r1 = "BRAVIA_ATV3_4K"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0185
            goto L_0x0111
        L_0x0185:
            r1 = 131(0x83, float:1.84E-43)
            goto L_0x089e
        L_0x0189:
            java.lang.String r1 = "Infinix-X572"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0193
            goto L_0x0111
        L_0x0193:
            r1 = 130(0x82, float:1.82E-43)
            goto L_0x089e
        L_0x0197:
            java.lang.String r1 = "PB2-670M"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01a1
            goto L_0x0111
        L_0x01a1:
            r1 = 129(0x81, float:1.81E-43)
            goto L_0x089e
        L_0x01a5:
            java.lang.String r1 = "santoni"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01af
            goto L_0x0111
        L_0x01af:
            r1 = 128(0x80, float:1.794E-43)
            goto L_0x089e
        L_0x01b3:
            java.lang.String r1 = "iball8735_9806"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01bd
            goto L_0x0111
        L_0x01bd:
            r1 = 127(0x7f, float:1.78E-43)
            goto L_0x089e
        L_0x01c1:
            java.lang.String r1 = "CPH1715"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01cb
            goto L_0x0111
        L_0x01cb:
            r1 = 126(0x7e, float:1.77E-43)
            goto L_0x089e
        L_0x01cf:
            java.lang.String r1 = "CPH1609"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01d9
            goto L_0x0111
        L_0x01d9:
            r1 = 125(0x7d, float:1.75E-43)
            goto L_0x089e
        L_0x01dd:
            java.lang.String r1 = "woods_f"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01e7
            goto L_0x0111
        L_0x01e7:
            r1 = 124(0x7c, float:1.74E-43)
            goto L_0x089e
        L_0x01eb:
            java.lang.String r1 = "htc_e56ml_dtul"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x01f5
            goto L_0x0111
        L_0x01f5:
            r1 = 123(0x7b, float:1.72E-43)
            goto L_0x089e
        L_0x01f9:
            java.lang.String r1 = "EverStar_S"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0203
            goto L_0x0111
        L_0x0203:
            r1 = 122(0x7a, float:1.71E-43)
            goto L_0x089e
        L_0x0207:
            java.lang.String r1 = "hwALE-H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0211
            goto L_0x0111
        L_0x0211:
            r1 = 121(0x79, float:1.7E-43)
            goto L_0x089e
        L_0x0215:
            java.lang.String r1 = "itel_S41"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x021f
            goto L_0x0111
        L_0x021f:
            r1 = 120(0x78, float:1.68E-43)
            goto L_0x089e
        L_0x0223:
            java.lang.String r1 = "LS-5017"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x022d
            goto L_0x0111
        L_0x022d:
            r1 = 119(0x77, float:1.67E-43)
            goto L_0x089e
        L_0x0231:
            java.lang.String r1 = "panell_d"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x023b
            goto L_0x0111
        L_0x023b:
            r1 = 118(0x76, float:1.65E-43)
            goto L_0x089e
        L_0x023f:
            java.lang.String r1 = "j2xlteins"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0249
            goto L_0x0111
        L_0x0249:
            r1 = 117(0x75, float:1.64E-43)
            goto L_0x089e
        L_0x024d:
            java.lang.String r1 = "A7000plus"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0257
            goto L_0x0111
        L_0x0257:
            r1 = 116(0x74, float:1.63E-43)
            goto L_0x089e
        L_0x025b:
            java.lang.String r1 = "manning"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0265
            goto L_0x0111
        L_0x0265:
            r1 = 115(0x73, float:1.61E-43)
            goto L_0x089e
        L_0x0269:
            java.lang.String r1 = "GIONEE_WBL7519"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0273
            goto L_0x0111
        L_0x0273:
            r1 = 114(0x72, float:1.6E-43)
            goto L_0x089e
        L_0x0277:
            java.lang.String r1 = "GIONEE_WBL7365"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0281
            goto L_0x0111
        L_0x0281:
            r1 = 113(0x71, float:1.58E-43)
            goto L_0x089e
        L_0x0285:
            java.lang.String r1 = "GIONEE_WBL5708"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x028f
            goto L_0x0111
        L_0x028f:
            r1 = 112(0x70, float:1.57E-43)
            goto L_0x089e
        L_0x0293:
            java.lang.String r1 = "QM16XE_U"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x029d
            goto L_0x0111
        L_0x029d:
            r1 = 111(0x6f, float:1.56E-43)
            goto L_0x089e
        L_0x02a1:
            java.lang.String r1 = "Pixi5-10_4G"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02ab
            goto L_0x0111
        L_0x02ab:
            r1 = 110(0x6e, float:1.54E-43)
            goto L_0x089e
        L_0x02af:
            java.lang.String r1 = "TB3-850M"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02b9
            goto L_0x0111
        L_0x02b9:
            r1 = 109(0x6d, float:1.53E-43)
            goto L_0x089e
        L_0x02bd:
            java.lang.String r1 = "TB3-850F"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02c7
            goto L_0x0111
        L_0x02c7:
            r1 = 108(0x6c, float:1.51E-43)
            goto L_0x089e
        L_0x02cb:
            java.lang.String r1 = "TB3-730X"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02d5
            goto L_0x0111
        L_0x02d5:
            r1 = 107(0x6b, float:1.5E-43)
            goto L_0x089e
        L_0x02d9:
            java.lang.String r1 = "TB3-730F"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02e3
            goto L_0x0111
        L_0x02e3:
            r1 = 106(0x6a, float:1.49E-43)
            goto L_0x089e
        L_0x02e7:
            java.lang.String r1 = "A7020a48"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02f1
            goto L_0x0111
        L_0x02f1:
            r1 = 105(0x69, float:1.47E-43)
            goto L_0x089e
        L_0x02f5:
            java.lang.String r1 = "A7010a48"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x02ff
            goto L_0x0111
        L_0x02ff:
            r1 = 104(0x68, float:1.46E-43)
            goto L_0x089e
        L_0x0303:
            java.lang.String r1 = "griffin"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x030d
            goto L_0x0111
        L_0x030d:
            r1 = 103(0x67, float:1.44E-43)
            goto L_0x089e
        L_0x0311:
            java.lang.String r1 = "marino_f"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x031b
            goto L_0x0111
        L_0x031b:
            r1 = 102(0x66, float:1.43E-43)
            goto L_0x089e
        L_0x031f:
            java.lang.String r1 = "CPY83_I00"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0329
            goto L_0x0111
        L_0x0329:
            r1 = 101(0x65, float:1.42E-43)
            goto L_0x089e
        L_0x032d:
            java.lang.String r1 = "A2016a40"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0337
            goto L_0x0111
        L_0x0337:
            r1 = 100
            goto L_0x089e
        L_0x033b:
            java.lang.String r1 = "le_x6"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0345
            goto L_0x0111
        L_0x0345:
            r1 = 99
            goto L_0x089e
        L_0x0349:
            java.lang.String r1 = "l5460"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0353
            goto L_0x0111
        L_0x0353:
            r1 = 98
            goto L_0x089e
        L_0x0357:
            java.lang.String r1 = "i9031"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0361
            goto L_0x0111
        L_0x0361:
            r1 = 97
            goto L_0x089e
        L_0x0365:
            java.lang.String r1 = "X3_HK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x036f
            goto L_0x0111
        L_0x036f:
            r1 = 96
            goto L_0x089e
        L_0x0373:
            java.lang.String r1 = "V23GB"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x037d
            goto L_0x0111
        L_0x037d:
            r1 = 95
            goto L_0x089e
        L_0x0381:
            java.lang.String r1 = "Q4310"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x038b
            goto L_0x0111
        L_0x038b:
            r1 = 94
            goto L_0x089e
        L_0x038f:
            java.lang.String r1 = "Q4260"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0399
            goto L_0x0111
        L_0x0399:
            r1 = 93
            goto L_0x089e
        L_0x039d:
            java.lang.String r1 = "PRO7S"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03a7
            goto L_0x0111
        L_0x03a7:
            r1 = 92
            goto L_0x089e
        L_0x03ab:
            java.lang.String r1 = "F3311"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03b5
            goto L_0x0111
        L_0x03b5:
            r1 = 91
            goto L_0x089e
        L_0x03b9:
            java.lang.String r1 = "F3215"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03c3
            goto L_0x0111
        L_0x03c3:
            r1 = 90
            goto L_0x089e
        L_0x03c7:
            java.lang.String r1 = "F3213"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03d1
            goto L_0x0111
        L_0x03d1:
            r1 = 89
            goto L_0x089e
        L_0x03d5:
            java.lang.String r1 = "F3211"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03df
            goto L_0x0111
        L_0x03df:
            r1 = 88
            goto L_0x089e
        L_0x03e3:
            java.lang.String r1 = "F3116"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03ed
            goto L_0x0111
        L_0x03ed:
            r1 = 87
            goto L_0x089e
        L_0x03f1:
            java.lang.String r1 = "F3113"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x03fb
            goto L_0x0111
        L_0x03fb:
            r1 = 86
            goto L_0x089e
        L_0x03ff:
            java.lang.String r1 = "F3111"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0409
            goto L_0x0111
        L_0x0409:
            r1 = 85
            goto L_0x089e
        L_0x040d:
            java.lang.String r1 = "E5643"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0417
            goto L_0x0111
        L_0x0417:
            r1 = 84
            goto L_0x089e
        L_0x041b:
            java.lang.String r1 = "A1601"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0425
            goto L_0x0111
        L_0x0425:
            r1 = 83
            goto L_0x089e
        L_0x0429:
            java.lang.String r1 = "Aura_Note_2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0433
            goto L_0x0111
        L_0x0433:
            r1 = 82
            goto L_0x089e
        L_0x0437:
            java.lang.String r1 = "602LV"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0441
            goto L_0x0111
        L_0x0441:
            r1 = 81
            goto L_0x089e
        L_0x0445:
            java.lang.String r1 = "601LV"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x044f
            goto L_0x0111
        L_0x044f:
            r1 = 80
            goto L_0x089e
        L_0x0453:
            java.lang.String r1 = "MEIZU_M5"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x045d
            goto L_0x0111
        L_0x045d:
            r1 = 79
            goto L_0x089e
        L_0x0461:
            java.lang.String r1 = "p212"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x046b
            goto L_0x0111
        L_0x046b:
            r1 = 78
            goto L_0x089e
        L_0x046f:
            java.lang.String r1 = "mido"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0479
            goto L_0x0111
        L_0x0479:
            r1 = 77
            goto L_0x089e
        L_0x047d:
            java.lang.String r1 = "kate"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0487
            goto L_0x0111
        L_0x0487:
            r1 = 76
            goto L_0x089e
        L_0x048b:
            java.lang.String r1 = "fugu"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0495
            goto L_0x0111
        L_0x0495:
            r1 = 75
            goto L_0x089e
        L_0x0499:
            java.lang.String r1 = "XE2X"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04a3
            goto L_0x0111
        L_0x04a3:
            r1 = 74
            goto L_0x089e
        L_0x04a7:
            java.lang.String r1 = "Q427"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04b1
            goto L_0x0111
        L_0x04b1:
            r1 = 73
            goto L_0x089e
        L_0x04b5:
            java.lang.String r1 = "Q350"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04bf
            goto L_0x0111
        L_0x04bf:
            r1 = 72
            goto L_0x089e
        L_0x04c3:
            java.lang.String r1 = "P681"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04cd
            goto L_0x0111
        L_0x04cd:
            r1 = 71
            goto L_0x089e
        L_0x04d1:
            java.lang.String r1 = "F04J"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04db
            goto L_0x0111
        L_0x04db:
            r1 = 70
            goto L_0x089e
        L_0x04df:
            java.lang.String r1 = "F04H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04e9
            goto L_0x0111
        L_0x04e9:
            r1 = 69
            goto L_0x089e
        L_0x04ed:
            java.lang.String r1 = "F03H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x04f7
            goto L_0x0111
        L_0x04f7:
            r1 = 68
            goto L_0x089e
        L_0x04fb:
            java.lang.String r1 = "F02H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0505
            goto L_0x0111
        L_0x0505:
            r1 = 67
            goto L_0x089e
        L_0x0509:
            java.lang.String r1 = "F01J"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0513
            goto L_0x0111
        L_0x0513:
            r1 = 66
            goto L_0x089e
        L_0x0517:
            java.lang.String r1 = "F01H"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0521
            goto L_0x0111
        L_0x0521:
            r1 = 65
            goto L_0x089e
        L_0x0525:
            java.lang.String r1 = "1714"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x052f
            goto L_0x0111
        L_0x052f:
            r1 = 64
            goto L_0x089e
        L_0x0533:
            java.lang.String r1 = "1713"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x053d
            goto L_0x0111
        L_0x053d:
            r1 = 63
            goto L_0x089e
        L_0x0541:
            java.lang.String r1 = "1601"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x054b
            goto L_0x0111
        L_0x054b:
            r1 = 62
            goto L_0x089e
        L_0x054f:
            java.lang.String r1 = "flo"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0559
            goto L_0x0111
        L_0x0559:
            r1 = 61
            goto L_0x089e
        L_0x055d:
            java.lang.String r1 = "deb"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0567
            goto L_0x0111
        L_0x0567:
            r1 = 60
            goto L_0x089e
        L_0x056b:
            java.lang.String r1 = "cv3"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0575
            goto L_0x0111
        L_0x0575:
            r1 = 59
            goto L_0x089e
        L_0x0579:
            java.lang.String r1 = "cv1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0583
            goto L_0x0111
        L_0x0583:
            r1 = 58
            goto L_0x089e
        L_0x0587:
            java.lang.String r1 = "Z80"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0591
            goto L_0x0111
        L_0x0591:
            r1 = 57
            goto L_0x089e
        L_0x0595:
            java.lang.String r1 = "QX1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x059f
            goto L_0x0111
        L_0x059f:
            r1 = 56
            goto L_0x089e
        L_0x05a3:
            java.lang.String r1 = "PLE"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05ad
            goto L_0x0111
        L_0x05ad:
            r1 = 55
            goto L_0x089e
        L_0x05b1:
            java.lang.String r1 = "P85"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05bb
            goto L_0x0111
        L_0x05bb:
            r1 = 54
            goto L_0x089e
        L_0x05bf:
            java.lang.String r1 = "MX6"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05c9
            goto L_0x0111
        L_0x05c9:
            r1 = 53
            goto L_0x089e
        L_0x05cd:
            java.lang.String r1 = "M5c"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05d7
            goto L_0x0111
        L_0x05d7:
            r1 = 52
            goto L_0x089e
        L_0x05db:
            java.lang.String r1 = "M04"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05e5
            goto L_0x0111
        L_0x05e5:
            r1 = 51
            goto L_0x089e
        L_0x05e9:
            java.lang.String r1 = "JGZ"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x05f3
            goto L_0x0111
        L_0x05f3:
            r1 = 50
            goto L_0x089e
        L_0x05f7:
            java.lang.String r1 = "mh"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0601
            goto L_0x0111
        L_0x0601:
            r1 = 49
            goto L_0x089e
        L_0x0605:
            java.lang.String r1 = "b5"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x060f
            goto L_0x0111
        L_0x060f:
            r1 = 48
            goto L_0x089e
        L_0x0613:
            java.lang.String r1 = "V5"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x061d
            goto L_0x0111
        L_0x061d:
            r1 = 47
            goto L_0x089e
        L_0x0621:
            java.lang.String r1 = "V1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x062b
            goto L_0x0111
        L_0x062b:
            r1 = 46
            goto L_0x089e
        L_0x062f:
            java.lang.String r1 = "Q5"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0639
            goto L_0x0111
        L_0x0639:
            r1 = 45
            goto L_0x089e
        L_0x063d:
            java.lang.String r1 = "C1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0647
            goto L_0x0111
        L_0x0647:
            r1 = 44
            goto L_0x089e
        L_0x064b:
            java.lang.String r1 = "woods_fn"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0655
            goto L_0x0111
        L_0x0655:
            r1 = 43
            goto L_0x089e
        L_0x0659:
            java.lang.String r1 = "ELUGA_A3_Pro"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0663
            goto L_0x0111
        L_0x0663:
            r1 = 42
            goto L_0x089e
        L_0x0667:
            java.lang.String r1 = "Z12_PRO"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0671
            goto L_0x0111
        L_0x0671:
            r1 = 41
            goto L_0x089e
        L_0x0675:
            java.lang.String r1 = "BLACK-1X"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x067f
            goto L_0x0111
        L_0x067f:
            r1 = 40
            goto L_0x089e
        L_0x0683:
            java.lang.String r1 = "taido_row"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x068d
            goto L_0x0111
        L_0x068d:
            r1 = 39
            goto L_0x089e
        L_0x0691:
            java.lang.String r1 = "Pixi4-7_3G"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x069b
            goto L_0x0111
        L_0x069b:
            r1 = 38
            goto L_0x089e
        L_0x069f:
            java.lang.String r1 = "GIONEE_GBL7360"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06a9
            goto L_0x0111
        L_0x06a9:
            r1 = 37
            goto L_0x089e
        L_0x06ad:
            java.lang.String r1 = "GiONEE_CBL7513"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06b7
            goto L_0x0111
        L_0x06b7:
            r1 = 36
            goto L_0x089e
        L_0x06bb:
            java.lang.String r1 = "OnePlus5T"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06c5
            goto L_0x0111
        L_0x06c5:
            r1 = 35
            goto L_0x089e
        L_0x06c9:
            java.lang.String r1 = "whyred"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06d3
            goto L_0x0111
        L_0x06d3:
            r1 = 34
            goto L_0x089e
        L_0x06d7:
            java.lang.String r1 = "watson"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06e1
            goto L_0x0111
        L_0x06e1:
            r1 = 33
            goto L_0x089e
        L_0x06e5:
            java.lang.String r1 = "SVP-DTV15"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06ef
            goto L_0x0111
        L_0x06ef:
            r1 = 32
            goto L_0x089e
        L_0x06f3:
            java.lang.String r1 = "A7000-a"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x06fd
            goto L_0x0111
        L_0x06fd:
            r1 = 31
            goto L_0x089e
        L_0x0701:
            java.lang.String r1 = "nicklaus_f"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x070b
            goto L_0x0111
        L_0x070b:
            r1 = 30
            goto L_0x089e
        L_0x070f:
            java.lang.String r1 = "tcl_eu"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0719
            goto L_0x0111
        L_0x0719:
            r1 = 29
            goto L_0x089e
        L_0x071d:
            java.lang.String r2 = "ELUGA_Ray_X"
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L_0x089e
            goto L_0x0111
        L_0x0727:
            java.lang.String r1 = "s905x018"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0731
            goto L_0x0111
        L_0x0731:
            r1 = 27
            goto L_0x089e
        L_0x0735:
            java.lang.String r1 = "A10-70L"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x073f
            goto L_0x0111
        L_0x073f:
            r1 = 26
            goto L_0x089e
        L_0x0743:
            java.lang.String r1 = "A10-70F"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x074d
            goto L_0x0111
        L_0x074d:
            r1 = 25
            goto L_0x089e
        L_0x0751:
            java.lang.String r1 = "namath"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x075b
            goto L_0x0111
        L_0x075b:
            r1 = 24
            goto L_0x089e
        L_0x075f:
            java.lang.String r1 = "Slate_Pro"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0769
            goto L_0x0111
        L_0x0769:
            r1 = 23
            goto L_0x089e
        L_0x076d:
            java.lang.String r1 = "iris60"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0777
            goto L_0x0111
        L_0x0777:
            r1 = 22
            goto L_0x089e
        L_0x077b:
            java.lang.String r1 = "BRAVIA_ATV2"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0785
            goto L_0x0111
        L_0x0785:
            r1 = 21
            goto L_0x089e
        L_0x0789:
            java.lang.String r1 = "GiONEE_GBL7319"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0793
            goto L_0x0111
        L_0x0793:
            r1 = 20
            goto L_0x089e
        L_0x0797:
            java.lang.String r1 = "panell_dt"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07a1
            goto L_0x0111
        L_0x07a1:
            r1 = 19
            goto L_0x089e
        L_0x07a5:
            java.lang.String r1 = "panell_ds"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07af
            goto L_0x0111
        L_0x07af:
            r1 = 18
            goto L_0x089e
        L_0x07b3:
            java.lang.String r1 = "panell_dl"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07bd
            goto L_0x0111
        L_0x07bd:
            r1 = 17
            goto L_0x089e
        L_0x07c1:
            java.lang.String r1 = "vernee_M5"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07cb
            goto L_0x0111
        L_0x07cb:
            r1 = 16
            goto L_0x089e
        L_0x07cf:
            java.lang.String r1 = "pacificrim"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07d9
            goto L_0x0111
        L_0x07d9:
            r1 = 15
            goto L_0x089e
        L_0x07dd:
            java.lang.String r1 = "Phantom6"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07e7
            goto L_0x0111
        L_0x07e7:
            r1 = 14
            goto L_0x089e
        L_0x07eb:
            java.lang.String r1 = "ComioS1"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x07f5
            goto L_0x0111
        L_0x07f5:
            r1 = 13
            goto L_0x089e
        L_0x07f9:
            java.lang.String r1 = "XT1663"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0803
            goto L_0x0111
        L_0x0803:
            r1 = 12
            goto L_0x089e
        L_0x0807:
            java.lang.String r1 = "RAIJIN"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0811
            goto L_0x0111
        L_0x0811:
            r1 = 11
            goto L_0x089e
        L_0x0815:
            java.lang.String r1 = "AquaPowerM"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x081f
            goto L_0x0111
        L_0x081f:
            r1 = 10
            goto L_0x089e
        L_0x0823:
            java.lang.String r1 = "PGN611"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x082d
            goto L_0x0111
        L_0x082d:
            r1 = 9
            goto L_0x089e
        L_0x0831:
            java.lang.String r1 = "PGN610"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x083b
            goto L_0x0111
        L_0x083b:
            r1 = 8
            goto L_0x089e
        L_0x083f:
            java.lang.String r1 = "PGN528"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0849
            goto L_0x0111
        L_0x0849:
            r1 = 7
            goto L_0x089e
        L_0x084b:
            java.lang.String r1 = "NX573J"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0855
            goto L_0x0111
        L_0x0855:
            r1 = 6
            goto L_0x089e
        L_0x0857:
            java.lang.String r1 = "NX541J"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0861
            goto L_0x0111
        L_0x0861:
            r1 = 5
            goto L_0x089e
        L_0x0863:
            java.lang.String r1 = "CP8676_I02"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x086d
            goto L_0x0111
        L_0x086d:
            r1 = 4
            goto L_0x089e
        L_0x086f:
            java.lang.String r1 = "K50a40"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0879
            goto L_0x0111
        L_0x0879:
            r1 = 3
            goto L_0x089e
        L_0x087b:
            java.lang.String r1 = "GIONEE_SWW1631"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0885
            goto L_0x0111
        L_0x0885:
            r1 = 2
            goto L_0x089e
        L_0x0887:
            java.lang.String r1 = "GIONEE_SWW1627"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x0891
            goto L_0x0111
        L_0x0891:
            r1 = 1
            goto L_0x089e
        L_0x0893:
            java.lang.String r1 = "GIONEE_SWW1609"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L_0x089d
            goto L_0x0111
        L_0x089d:
            r1 = 0
        L_0x089e:
            switch(r1) {
                case 0: goto L_0x08ad;
                case 1: goto L_0x08ad;
                case 2: goto L_0x08ad;
                case 3: goto L_0x08ad;
                case 4: goto L_0x08ad;
                case 5: goto L_0x08ad;
                case 6: goto L_0x08ad;
                case 7: goto L_0x08ad;
                case 8: goto L_0x08ad;
                case 9: goto L_0x08ad;
                case 10: goto L_0x08ad;
                case 11: goto L_0x08ad;
                case 12: goto L_0x08ad;
                case 13: goto L_0x08ad;
                case 14: goto L_0x08ad;
                case 15: goto L_0x08ad;
                case 16: goto L_0x08ad;
                case 17: goto L_0x08ad;
                case 18: goto L_0x08ad;
                case 19: goto L_0x08ad;
                case 20: goto L_0x08ad;
                case 21: goto L_0x08ad;
                case 22: goto L_0x08ad;
                case 23: goto L_0x08ad;
                case 24: goto L_0x08ad;
                case 25: goto L_0x08ad;
                case 26: goto L_0x08ad;
                case 27: goto L_0x08ad;
                case 28: goto L_0x08ad;
                case 29: goto L_0x08ad;
                case 30: goto L_0x08ad;
                case 31: goto L_0x08ad;
                case 32: goto L_0x08ad;
                case 33: goto L_0x08ad;
                case 34: goto L_0x08ad;
                case 35: goto L_0x08ad;
                case 36: goto L_0x08ad;
                case 37: goto L_0x08ad;
                case 38: goto L_0x08ad;
                case 39: goto L_0x08ad;
                case 40: goto L_0x08ad;
                case 41: goto L_0x08ad;
                case 42: goto L_0x08ad;
                case 43: goto L_0x08ad;
                case 44: goto L_0x08ad;
                case 45: goto L_0x08ad;
                case 46: goto L_0x08ad;
                case 47: goto L_0x08ad;
                case 48: goto L_0x08ad;
                case 49: goto L_0x08ad;
                case 50: goto L_0x08ad;
                case 51: goto L_0x08ad;
                case 52: goto L_0x08ad;
                case 53: goto L_0x08ad;
                case 54: goto L_0x08ad;
                case 55: goto L_0x08ad;
                case 56: goto L_0x08ad;
                case 57: goto L_0x08ad;
                case 58: goto L_0x08ad;
                case 59: goto L_0x08ad;
                case 60: goto L_0x08ad;
                case 61: goto L_0x08ad;
                case 62: goto L_0x08ad;
                case 63: goto L_0x08ad;
                case 64: goto L_0x08ad;
                case 65: goto L_0x08ad;
                case 66: goto L_0x08ad;
                case 67: goto L_0x08ad;
                case 68: goto L_0x08ad;
                case 69: goto L_0x08ad;
                case 70: goto L_0x08ad;
                case 71: goto L_0x08ad;
                case 72: goto L_0x08ad;
                case 73: goto L_0x08ad;
                case 74: goto L_0x08ad;
                case 75: goto L_0x08ad;
                case 76: goto L_0x08ad;
                case 77: goto L_0x08ad;
                case 78: goto L_0x08ad;
                case 79: goto L_0x08ad;
                case 80: goto L_0x08ad;
                case 81: goto L_0x08ad;
                case 82: goto L_0x08ad;
                case 83: goto L_0x08ad;
                case 84: goto L_0x08ad;
                case 85: goto L_0x08ad;
                case 86: goto L_0x08ad;
                case 87: goto L_0x08ad;
                case 88: goto L_0x08ad;
                case 89: goto L_0x08ad;
                case 90: goto L_0x08ad;
                case 91: goto L_0x08ad;
                case 92: goto L_0x08ad;
                case 93: goto L_0x08ad;
                case 94: goto L_0x08ad;
                case 95: goto L_0x08ad;
                case 96: goto L_0x08ad;
                case 97: goto L_0x08ad;
                case 98: goto L_0x08ad;
                case 99: goto L_0x08ad;
                case 100: goto L_0x08ad;
                case 101: goto L_0x08ad;
                case 102: goto L_0x08ad;
                case 103: goto L_0x08ad;
                case 104: goto L_0x08ad;
                case 105: goto L_0x08ad;
                case 106: goto L_0x08ad;
                case 107: goto L_0x08ad;
                case 108: goto L_0x08ad;
                case 109: goto L_0x08ad;
                case 110: goto L_0x08ad;
                case 111: goto L_0x08ad;
                case 112: goto L_0x08ad;
                case 113: goto L_0x08ad;
                case 114: goto L_0x08ad;
                case 115: goto L_0x08ad;
                case 116: goto L_0x08ad;
                case 117: goto L_0x08ad;
                case 118: goto L_0x08ad;
                case 119: goto L_0x08ad;
                case 120: goto L_0x08ad;
                case 121: goto L_0x08ad;
                case 122: goto L_0x08ad;
                case 123: goto L_0x08ad;
                case 124: goto L_0x08ad;
                case 125: goto L_0x08ad;
                case 126: goto L_0x08ad;
                case 127: goto L_0x08ad;
                case 128: goto L_0x08ad;
                case 129: goto L_0x08ad;
                case 130: goto L_0x08ad;
                case 131: goto L_0x08ad;
                case 132: goto L_0x08ad;
                case 133: goto L_0x08ad;
                case 134: goto L_0x08ad;
                case 135: goto L_0x08ad;
                case 136: goto L_0x08ad;
                case 137: goto L_0x08ad;
                case 138: goto L_0x08ad;
                case 139: goto L_0x08ad;
                default: goto L_0x08a1;
            }
        L_0x08a1:
            r12.hashCode()
            java.lang.String r0 = "JSN-L21"
            boolean r0 = r12.equals(r0)
            if (r0 != 0) goto L_0x08ad
            goto L_0x08ae
        L_0x08ad:
            return r10
        L_0x08ae:
            return r9
        L_0x08af:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.evaluateDeviceNeedsSetOutputSurfaceWorkaround():boolean");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x007a, code lost:
        if (r3.equals(com.google.android.exoplayer2.util.MimeTypes.VIDEO_AV1) == false) goto L_0x003f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0021, code lost:
        r10 = ((java.lang.Integer) r10.first).intValue();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getCodecMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo r9, com.google.android.exoplayer2.Format r10) {
        /*
            int r0 = r10.width
            int r1 = r10.height
            r2 = -1
            if (r0 == r2) goto L_0x00e5
            if (r1 != r2) goto L_0x000b
            goto L_0x00e5
        L_0x000b:
            java.lang.String r3 = r10.sampleMimeType
            java.lang.String r4 = "video/dolby-vision"
            boolean r4 = r4.equals(r3)
            java.lang.String r5 = "video/avc"
            java.lang.String r6 = "video/hevc"
            r7 = 1
            r8 = 2
            if (r4 == 0) goto L_0x0034
            android.util.Pair r10 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getCodecProfileAndLevel(r10)
            if (r10 == 0) goto L_0x0033
            java.lang.Object r10 = r10.first
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            r3 = 512(0x200, float:7.175E-43)
            if (r10 == r3) goto L_0x0031
            if (r10 == r7) goto L_0x0031
            if (r10 != r8) goto L_0x0033
        L_0x0031:
            r3 = r5
            goto L_0x0034
        L_0x0033:
            r3 = r6
        L_0x0034:
            r3.hashCode()
            int r10 = r3.hashCode()
            r4 = 4
            switch(r10) {
                case -1664118616: goto L_0x007d;
                case -1662735862: goto L_0x0074;
                case -1662541442: goto L_0x006b;
                case 1187890754: goto L_0x0060;
                case 1331836730: goto L_0x0057;
                case 1599127256: goto L_0x004c;
                case 1599127257: goto L_0x0041;
                default: goto L_0x003f;
            }
        L_0x003f:
            r7 = -1
            goto L_0x0087
        L_0x0041:
            java.lang.String r10 = "video/x-vnd.on2.vp9"
            boolean r10 = r3.equals(r10)
            if (r10 != 0) goto L_0x004a
            goto L_0x003f
        L_0x004a:
            r7 = 6
            goto L_0x0087
        L_0x004c:
            java.lang.String r10 = "video/x-vnd.on2.vp8"
            boolean r10 = r3.equals(r10)
            if (r10 != 0) goto L_0x0055
            goto L_0x003f
        L_0x0055:
            r7 = 5
            goto L_0x0087
        L_0x0057:
            boolean r10 = r3.equals(r5)
            if (r10 != 0) goto L_0x005e
            goto L_0x003f
        L_0x005e:
            r7 = 4
            goto L_0x0087
        L_0x0060:
            java.lang.String r10 = "video/mp4v-es"
            boolean r10 = r3.equals(r10)
            if (r10 != 0) goto L_0x0069
            goto L_0x003f
        L_0x0069:
            r7 = 3
            goto L_0x0087
        L_0x006b:
            boolean r10 = r3.equals(r6)
            if (r10 != 0) goto L_0x0072
            goto L_0x003f
        L_0x0072:
            r7 = 2
            goto L_0x0087
        L_0x0074:
            java.lang.String r10 = "video/av01"
            boolean r10 = r3.equals(r10)
            if (r10 != 0) goto L_0x0087
            goto L_0x003f
        L_0x007d:
            java.lang.String r10 = "video/3gpp"
            boolean r10 = r3.equals(r10)
            if (r10 != 0) goto L_0x0086
            goto L_0x003f
        L_0x0086:
            r7 = 0
        L_0x0087:
            switch(r7) {
                case 0: goto L_0x00de;
                case 1: goto L_0x00de;
                case 2: goto L_0x00d1;
                case 3: goto L_0x00de;
                case 4: goto L_0x0092;
                case 5: goto L_0x00de;
                case 6: goto L_0x008b;
                default: goto L_0x008a;
            }
        L_0x008a:
            return r2
        L_0x008b:
            int r0 = r0 * r1
            int r9 = getMaxSampleSize(r0, r4)
            return r9
        L_0x0092:
            java.lang.String r10 = com.google.android.exoplayer2.util.Util.MODEL
            java.lang.String r3 = "BRAVIA 4K 2015"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L_0x00d0
            java.lang.String r3 = com.google.android.exoplayer2.util.Util.MANUFACTURER
            java.lang.String r4 = "Amazon"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L_0x00bb
            java.lang.String r3 = "KFSOWI"
            boolean r3 = r3.equals(r10)
            if (r3 != 0) goto L_0x00d0
            java.lang.String r3 = "AFTS"
            boolean r10 = r3.equals(r10)
            if (r10 == 0) goto L_0x00bb
            boolean r9 = r9.secure
            if (r9 == 0) goto L_0x00bb
            goto L_0x00d0
        L_0x00bb:
            r9 = 16
            int r10 = com.google.android.exoplayer2.util.Util.ceilDivide((int) r0, (int) r9)
            int r0 = com.google.android.exoplayer2.util.Util.ceilDivide((int) r1, (int) r9)
            int r10 = r10 * r0
            int r10 = r10 * 16
            int r10 = r10 * 16
            int r9 = getMaxSampleSize(r10, r8)
            return r9
        L_0x00d0:
            return r2
        L_0x00d1:
            r9 = 2097152(0x200000, float:2.938736E-39)
            int r0 = r0 * r1
            int r10 = getMaxSampleSize(r0, r8)
            int r9 = java.lang.Math.max(r9, r10)
            return r9
        L_0x00de:
            int r0 = r0 * r1
            int r9 = getMaxSampleSize(r0, r8)
            return r9
        L_0x00e5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.getCodecMaxInputSize(com.google.android.exoplayer2.mediacodec.MediaCodecInfo, com.google.android.exoplayer2.Format):int");
    }

    @Nullable
    private static Point getCodecMaxSize(MediaCodecInfo mediaCodecInfo, Format format) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13 = format.height;
        int i14 = format.width;
        if (i13 > i14) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = i13;
        } else {
            i10 = i14;
        }
        if (z10) {
            i13 = i14;
        }
        float f10 = ((float) i13) / ((float) i10);
        for (int i15 : STANDARD_LONG_EDGE_VIDEO_PX) {
            int i16 = (int) (((float) i15) * f10);
            if (i15 <= i10 || i16 <= i13) {
                break;
            }
            if (Util.SDK_INT >= 21) {
                if (z10) {
                    i12 = i16;
                } else {
                    i12 = i15;
                }
                if (!z10) {
                    i15 = i16;
                }
                Point alignVideoSizeV21 = mediaCodecInfo.alignVideoSizeV21(i12, i15);
                if (mediaCodecInfo.isVideoSizeAndRateSupportedV21(alignVideoSizeV21.x, alignVideoSizeV21.y, (double) format.frameRate)) {
                    return alignVideoSizeV21;
                }
            } else {
                try {
                    int ceilDivide = Util.ceilDivide(i15, 16) * 16;
                    int ceilDivide2 = Util.ceilDivide(i16, 16) * 16;
                    if (ceilDivide * ceilDivide2 <= MediaCodecUtil.maxH264DecodableFrameSize()) {
                        if (z10) {
                            i11 = ceilDivide2;
                        } else {
                            i11 = ceilDivide;
                        }
                        if (!z10) {
                            ceilDivide = ceilDivide2;
                        }
                        return new Point(i11, ceilDivide);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    protected static int getMaxInputSize(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.maxInputSize == -1) {
            return getCodecMaxInputSize(mediaCodecInfo, format);
        }
        int size = format.initializationData.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += format.initializationData.get(i11).length;
        }
        return format.maxInputSize + i10;
    }

    private static int getMaxSampleSize(int i10, int i11) {
        return (i10 * 3) / (i11 * 2);
    }

    private static boolean isBufferLate(long j10) {
        return j10 < -30000;
    }

    private static boolean isBufferVeryLate(long j10) {
        return j10 < -500000;
    }

    private void maybeNotifyDroppedFrames() {
        if (this.droppedFrames > 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.eventDispatcher.droppedFrames(this.droppedFrames, elapsedRealtime - this.droppedFrameAccumulationStartTimeMs);
            this.droppedFrames = 0;
            this.droppedFrameAccumulationStartTimeMs = elapsedRealtime;
        }
    }

    private void maybeNotifyVideoFrameProcessingOffset() {
        int i10 = this.videoFrameProcessingOffsetCount;
        if (i10 != 0) {
            this.eventDispatcher.reportVideoFrameProcessingOffset(this.totalVideoFrameProcessingOffsetUs, i10);
            this.totalVideoFrameProcessingOffsetUs = 0;
            this.videoFrameProcessingOffsetCount = 0;
        }
    }

    /* access modifiers changed from: private */
    public void maybeNotifyVideoSizeChanged(VideoSize videoSize) {
        if (!videoSize.equals(VideoSize.UNKNOWN) && !videoSize.equals(this.reportedVideoSize)) {
            this.reportedVideoSize = videoSize;
            this.eventDispatcher.videoSizeChanged(videoSize);
        }
    }

    private void maybeRenotifyRenderedFirstFrame() {
        if (this.haveReportedFirstFrameRenderedForCurrentSurface) {
            this.eventDispatcher.renderedFirstFrame(this.displaySurface);
        }
    }

    private void maybeRenotifyVideoSizeChanged() {
        VideoSize videoSize = this.reportedVideoSize;
        if (videoSize != null) {
            this.eventDispatcher.videoSizeChanged(videoSize);
        }
    }

    /* access modifiers changed from: private */
    public void notifyFrameMetadataListener(long j10, long j11, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.frameMetadataListener;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.onVideoFrameAboutToBeRendered(j10, j11, format, getCodecOutputMediaFormat());
        }
    }

    /* access modifiers changed from: private */
    public void onProcessedTunneledEndOfStream() {
        setPendingOutputEndOfStream();
    }

    @RequiresApi
    private void releasePlaceholderSurface() {
        Surface surface = this.displaySurface;
        PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
        if (surface == placeholderSurface2) {
            this.displaySurface = null;
        }
        placeholderSurface2.release();
        this.placeholderSurface = null;
    }

    private void renderOutputBufferNow(MediaCodecAdapter mediaCodecAdapter, Format format, int i10, long j10, boolean z10) {
        long j11;
        if (this.videoFrameProcessorManager.isEnabled()) {
            j11 = this.videoFrameProcessorManager.getCorrectedFramePresentationTimeUs(j10, getOutputStreamOffsetUs()) * 1000;
        } else {
            j11 = System.nanoTime();
        }
        if (z10) {
            notifyFrameMetadataListener(j10, j11, format);
        }
        if (Util.SDK_INT >= 21) {
            renderOutputBufferV21(mediaCodecAdapter, i10, j10, j11);
        } else {
            renderOutputBuffer(mediaCodecAdapter, i10, j10);
        }
    }

    @RequiresApi
    private static void setHdr10PlusInfoV29(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.setParameters(bundle);
    }

    private void setJoiningDeadlineMs() {
        long j10;
        if (this.allowedJoiningTimeMs > 0) {
            j10 = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
        } else {
            j10 = C.TIME_UNSET;
        }
        this.joiningDeadlineMs = j10;
    }

    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void setOutput(@androidx.annotation.Nullable java.lang.Object r5) throws com.google.android.exoplayer2.ExoPlaybackException {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.view.Surface
            if (r0 == 0) goto L_0x0007
            android.view.Surface r5 = (android.view.Surface) r5
            goto L_0x0008
        L_0x0007:
            r5 = 0
        L_0x0008:
            if (r5 != 0) goto L_0x0026
            com.google.android.exoplayer2.video.PlaceholderSurface r0 = r4.placeholderSurface
            if (r0 == 0) goto L_0x0010
            r5 = r0
            goto L_0x0026
        L_0x0010:
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r0 = r4.getCodecInfo()
            if (r0 == 0) goto L_0x0026
            boolean r1 = r4.shouldUsePlaceholderSurface(r0)
            if (r1 == 0) goto L_0x0026
            android.content.Context r5 = r4.context
            boolean r0 = r0.secure
            com.google.android.exoplayer2.video.PlaceholderSurface r5 = com.google.android.exoplayer2.video.PlaceholderSurface.newInstanceV17(r5, r0)
            r4.placeholderSurface = r5
        L_0x0026:
            android.view.Surface r0 = r4.displaySurface
            if (r0 == r5) goto L_0x0092
            r4.displaySurface = r5
            com.google.android.exoplayer2.video.VideoFrameReleaseHelper r0 = r4.frameReleaseHelper
            r0.onSurfaceChanged(r5)
            r0 = 0
            r4.haveReportedFirstFrameRenderedForCurrentSurface = r0
            int r0 = r4.getState()
            com.google.android.exoplayer2.mediacodec.MediaCodecAdapter r1 = r4.getCodec()
            if (r1 == 0) goto L_0x005c
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager r2 = r4.videoFrameProcessorManager
            boolean r2 = r2.isEnabled()
            if (r2 != 0) goto L_0x005c
            int r2 = com.google.android.exoplayer2.util.Util.SDK_INT
            r3 = 23
            if (r2 < r3) goto L_0x0056
            if (r5 == 0) goto L_0x0056
            boolean r2 = r4.codecNeedsSetOutputSurfaceWorkaround
            if (r2 != 0) goto L_0x0056
            r4.setOutputSurfaceV23(r1, r5)
            goto L_0x005c
        L_0x0056:
            r4.releaseCodec()
            r4.maybeInitCodecOrBypass()
        L_0x005c:
            if (r5 == 0) goto L_0x007e
            com.google.android.exoplayer2.video.PlaceholderSurface r1 = r4.placeholderSurface
            if (r5 == r1) goto L_0x007e
            r4.maybeRenotifyVideoSizeChanged()
            r4.clearRenderedFirstFrame()
            r1 = 2
            if (r0 != r1) goto L_0x006e
            r4.setJoiningDeadlineMs()
        L_0x006e:
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager r0 = r4.videoFrameProcessorManager
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L_0x009e
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager r0 = r4.videoFrameProcessorManager
            com.google.android.exoplayer2.util.Size r1 = com.google.android.exoplayer2.util.Size.UNKNOWN
            r0.setOutputSurfaceInfo(r5, r1)
            goto L_0x009e
        L_0x007e:
            r4.clearReportedVideoSize()
            r4.clearRenderedFirstFrame()
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager r5 = r4.videoFrameProcessorManager
            boolean r5 = r5.isEnabled()
            if (r5 == 0) goto L_0x009e
            com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager r5 = r4.videoFrameProcessorManager
            r5.clearOutputSurfaceInfo()
            goto L_0x009e
        L_0x0092:
            if (r5 == 0) goto L_0x009e
            com.google.android.exoplayer2.video.PlaceholderSurface r0 = r4.placeholderSurface
            if (r5 == r0) goto L_0x009e
            r4.maybeRenotifyVideoSizeChanged()
            r4.maybeRenotifyRenderedFirstFrame()
        L_0x009e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.setOutput(java.lang.Object):void");
    }

    /* access modifiers changed from: private */
    public boolean shouldForceRender(long j10, long j11) {
        boolean z10;
        boolean z11;
        if (getState() == 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.renderedFirstFrameAfterEnable ? this.renderedFirstFrameAfterReset : !z10 && !this.mayRenderFirstFrameAfterEnableIfNotStarted) {
            z11 = false;
        } else {
            z11 = true;
        }
        long elapsedRealtime = (SystemClock.elapsedRealtime() * 1000) - this.lastRenderRealtimeUs;
        if (this.joiningDeadlineMs == C.TIME_UNSET && j10 >= getOutputStreamOffsetUs()) {
            if (z11) {
                return true;
            }
            if (!z10 || !shouldForceRenderOutputBuffer(j11, elapsedRealtime)) {
                return false;
            }
            return true;
        }
        return false;
    }

    private boolean shouldUsePlaceholderSurface(MediaCodecInfo mediaCodecInfo) {
        if (Util.SDK_INT < 23 || this.tunneling || codecNeedsSetOutputSurfaceWorkaround(mediaCodecInfo.name) || (mediaCodecInfo.secure && !PlaceholderSurface.isSecureSupported(this.context))) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public DecoderReuseEvaluation canReuseCodec(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        int i10;
        DecoderReuseEvaluation canReuseCodec = mediaCodecInfo.canReuseCodec(format, format2);
        int i11 = canReuseCodec.discardReasons;
        int i12 = format2.width;
        CodecMaxValues codecMaxValues2 = this.codecMaxValues;
        if (i12 > codecMaxValues2.width || format2.height > codecMaxValues2.height) {
            i11 |= 256;
        }
        if (getMaxInputSize(mediaCodecInfo, format2) > this.codecMaxValues.inputSize) {
            i11 |= 64;
        }
        int i13 = i11;
        String str = mediaCodecInfo.name;
        if (i13 != 0) {
            i10 = 0;
        } else {
            i10 = canReuseCodec.result;
        }
        return new DecoderReuseEvaluation(str, format, format2, i10, i13);
    }

    /* access modifiers changed from: protected */
    public boolean codecNeedsSetOutputSurfaceWorkaround(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            if (!evaluatedDeviceNeedsSetOutputSurfaceWorkaround) {
                deviceNeedsSetOutputSurfaceWorkaround = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                evaluatedDeviceNeedsSetOutputSurfaceWorkaround = true;
            }
        }
        return deviceNeedsSetOutputSurfaceWorkaround;
    }

    /* access modifiers changed from: protected */
    public MediaCodecDecoderException createDecoderException(Throwable th2, @Nullable MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th2, mediaCodecInfo, this.displaySurface);
    }

    /* access modifiers changed from: protected */
    public void dropOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("dropVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        updateDroppedBufferCounters(0, 1);
    }

    /* access modifiers changed from: protected */
    public Pair<ColorInfo, ColorInfo> experimentalGetVideoFrameProcessorColorConfiguration(@Nullable ColorInfo colorInfo) {
        if (!ColorInfo.isTransferHdr(colorInfo)) {
            ColorInfo colorInfo2 = ColorInfo.SDR_BT709_LIMITED;
            return Pair.create(colorInfo2, colorInfo2);
        } else if (colorInfo.colorTransfer == 7) {
            return Pair.create(colorInfo, colorInfo.buildUpon().setColorTransfer(6).build());
        } else {
            return Pair.create(colorInfo, colorInfo);
        }
    }

    /* access modifiers changed from: protected */
    public CodecMaxValues getCodecMaxValues(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        boolean z10;
        int codecMaxInputSize;
        int i10 = format.width;
        int i11 = format.height;
        int maxInputSize = getMaxInputSize(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (!(maxInputSize == -1 || (codecMaxInputSize = getCodecMaxInputSize(mediaCodecInfo, format)) == -1)) {
                maxInputSize = Math.min((int) (((float) maxInputSize) * INITIAL_FORMAT_MAX_INPUT_SIZE_SCALE_FACTOR), codecMaxInputSize);
            }
            return new CodecMaxValues(i10, i11, maxInputSize);
        }
        int length = formatArr.length;
        boolean z11 = false;
        for (int i12 = 0; i12 < length; i12++) {
            Format format2 = formatArr[i12];
            if (format.colorInfo != null && format2.colorInfo == null) {
                format2 = format2.buildUpon().setColorInfo(format.colorInfo).build();
            }
            if (mediaCodecInfo.canReuseCodec(format, format2).result != 0) {
                int i13 = format2.width;
                if (i13 == -1 || format2.height == -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 |= z10;
                i10 = Math.max(i10, i13);
                i11 = Math.max(i11, format2.height);
                maxInputSize = Math.max(maxInputSize, getMaxInputSize(mediaCodecInfo, format2));
            }
        }
        if (z11) {
            Log.w(TAG, "Resolutions unknown. Codec max resolution: " + i10 + "x" + i11);
            Point codecMaxSize = getCodecMaxSize(mediaCodecInfo, format);
            if (codecMaxSize != null) {
                i10 = Math.max(i10, codecMaxSize.x);
                i11 = Math.max(i11, codecMaxSize.y);
                maxInputSize = Math.max(maxInputSize, getCodecMaxInputSize(mediaCodecInfo, format.buildUpon().setWidth(i10).setHeight(i11).build()));
                Log.w(TAG, "Codec max resolution adjusted to: " + i10 + "x" + i11);
            }
        }
        return new CodecMaxValues(i10, i11, maxInputSize);
    }

    /* access modifiers changed from: protected */
    public boolean getCodecNeedsEosPropagation() {
        return this.tunneling && Util.SDK_INT < 23;
    }

    /* access modifiers changed from: protected */
    public float getCodecOperatingRateV23(float f10, Format format, Format[] formatArr) {
        float f11 = -1.0f;
        for (Format format2 : formatArr) {
            float f12 = format2.frameRate;
            if (f12 != -1.0f) {
                f11 = Math.max(f11, f12);
            }
        }
        if (f11 == -1.0f) {
            return -1.0f;
        }
        return f11 * f10;
    }

    /* access modifiers changed from: protected */
    public List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector mediaCodecSelector, Format format, boolean z10) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(getDecoderInfos(this.context, mediaCodecSelector, format, z10, this.tunneling), format);
    }

    /* access modifiers changed from: protected */
    @TargetApi(17)
    public MediaCodecAdapter.Configuration getMediaCodecConfiguration(MediaCodecInfo mediaCodecInfo, Format format, @Nullable MediaCrypto mediaCrypto, float f10) {
        int i10;
        Surface surface;
        PlaceholderSurface placeholderSurface2 = this.placeholderSurface;
        if (!(placeholderSurface2 == null || placeholderSurface2.secure == mediaCodecInfo.secure)) {
            releasePlaceholderSurface();
        }
        String str = mediaCodecInfo.codecMimeType;
        CodecMaxValues codecMaxValues2 = getCodecMaxValues(mediaCodecInfo, format, getStreamFormats());
        this.codecMaxValues = codecMaxValues2;
        boolean z10 = this.deviceNeedsNoPostProcessWorkaround;
        if (this.tunneling) {
            i10 = this.tunnelingAudioSessionId;
        } else {
            i10 = 0;
        }
        MediaFormat mediaFormat = getMediaFormat(format, str, codecMaxValues2, f10, z10, i10);
        if (this.displaySurface == null) {
            if (shouldUsePlaceholderSurface(mediaCodecInfo)) {
                if (this.placeholderSurface == null) {
                    this.placeholderSurface = PlaceholderSurface.newInstanceV17(this.context, mediaCodecInfo.secure);
                }
                this.displaySurface = this.placeholderSurface;
            } else {
                throw new IllegalStateException();
            }
        }
        if (this.videoFrameProcessorManager.isEnabled()) {
            mediaFormat = this.videoFrameProcessorManager.amendMediaFormatKeys(mediaFormat);
        }
        if (this.videoFrameProcessorManager.isEnabled()) {
            surface = this.videoFrameProcessorManager.getInputSurface();
        } else {
            surface = this.displaySurface;
        }
        return MediaCodecAdapter.Configuration.createForVideoDecoding(mediaCodecInfo, mediaFormat, format, surface, mediaCrypto);
    }

    /* access modifiers changed from: protected */
    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    public MediaFormat getMediaFormat(Format format, String str, CodecMaxValues codecMaxValues2, float f10, boolean z10, int i10) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.width);
        mediaFormat.setInteger("height", format.height);
        MediaFormatUtil.setCsdBuffers(mediaFormat, format.initializationData);
        MediaFormatUtil.maybeSetFloat(mediaFormat, "frame-rate", format.frameRate);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "rotation-degrees", format.rotationDegrees);
        MediaFormatUtil.maybeSetColorInfo(mediaFormat, format.colorInfo);
        if (MimeTypes.VIDEO_DOLBY_VISION.equals(format.sampleMimeType) && (codecProfileAndLevel = MediaCodecUtil.getCodecProfileAndLevel(format)) != null) {
            MediaFormatUtil.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues2.width);
        mediaFormat.setInteger("max-height", codecMaxValues2.height);
        MediaFormatUtil.maybeSetInteger(mediaFormat, "max-input-size", codecMaxValues2.inputSize);
        if (Util.SDK_INT >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f10 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f10);
            }
        }
        if (z10) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i10 != 0) {
            configureTunnelingV21(mediaFormat, i10);
        }
        return mediaFormat;
    }

    public String getName() {
        return TAG;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public Surface getSurface() {
        return this.displaySurface;
    }

    /* access modifiers changed from: protected */
    @TargetApi(29)
    public void handleInputBufferSupplementalData(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.codecHandlesHdr10PlusOutOfBandMetadata) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.checkNotNull(decoderInputBuffer.supplementalData);
            if (byteBuffer.remaining() >= 7) {
                byte b10 = byteBuffer.get();
                short s10 = byteBuffer.getShort();
                short s11 = byteBuffer.getShort();
                byte b11 = byteBuffer.get();
                byte b12 = byteBuffer.get();
                byteBuffer.position(0);
                if (b10 != -75 || s10 != 60 || s11 != 1 || b11 != 4) {
                    return;
                }
                if (b12 == 0 || b12 == 1) {
                    byte[] bArr = new byte[byteBuffer.remaining()];
                    byteBuffer.get(bArr);
                    byteBuffer.position(0);
                    setHdr10PlusInfoV29(getCodec(), bArr);
                }
            }
        }
    }

    public void handleMessage(int i10, @Nullable Object obj) throws ExoPlaybackException {
        Surface surface;
        if (i10 == 1) {
            setOutput(obj);
        } else if (i10 == 7) {
            this.frameMetadataListener = (VideoFrameMetadataListener) obj;
        } else if (i10 == 10) {
            int intValue = ((Integer) obj).intValue();
            if (this.tunnelingAudioSessionId != intValue) {
                this.tunnelingAudioSessionId = intValue;
                if (this.tunneling) {
                    releaseCodec();
                }
            }
        } else if (i10 == 4) {
            this.scalingMode = ((Integer) obj).intValue();
            MediaCodecAdapter codec = getCodec();
            if (codec != null) {
                codec.setVideoScalingMode(this.scalingMode);
            }
        } else if (i10 == 5) {
            this.frameReleaseHelper.setChangeFrameRateStrategy(((Integer) obj).intValue());
        } else if (i10 == 13) {
            this.videoFrameProcessorManager.setVideoEffects((List) Assertions.checkNotNull(obj));
        } else if (i10 != 14) {
            super.handleMessage(i10, obj);
        } else {
            Size size = (Size) Assertions.checkNotNull(obj);
            if (size.getWidth() != 0 && size.getHeight() != 0 && (surface = this.displaySurface) != null) {
                this.videoFrameProcessorManager.setOutputSurfaceInfo(surface, size);
            }
        }
    }

    public boolean isEnded() {
        boolean isEnded = super.isEnded();
        if (this.videoFrameProcessorManager.isEnabled()) {
            return isEnded & this.videoFrameProcessorManager.releasedLastFrame();
        }
        return isEnded;
    }

    public boolean isReady() {
        PlaceholderSurface placeholderSurface2;
        if (super.isReady() && ((!this.videoFrameProcessorManager.isEnabled() || this.videoFrameProcessorManager.isReady()) && (this.renderedFirstFrameAfterReset || (((placeholderSurface2 = this.placeholderSurface) != null && this.displaySurface == placeholderSurface2) || getCodec() == null || this.tunneling)))) {
            this.joiningDeadlineMs = C.TIME_UNSET;
            return true;
        } else if (this.joiningDeadlineMs == C.TIME_UNSET) {
            return false;
        } else {
            if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
                return true;
            }
            this.joiningDeadlineMs = C.TIME_UNSET;
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public boolean maybeDropBuffersToKeyframe(long j10, boolean z10) throws ExoPlaybackException {
        int skipSource = skipSource(j10);
        if (skipSource == 0) {
            return false;
        }
        if (z10) {
            DecoderCounters decoderCounters = this.decoderCounters;
            decoderCounters.skippedInputBufferCount += skipSource;
            decoderCounters.skippedOutputBufferCount += this.buffersInCodecCount;
        } else {
            this.decoderCounters.droppedToKeyframeCount++;
            updateDroppedBufferCounters(skipSource, this.buffersInCodecCount);
        }
        flushOrReinitializeCodec();
        if (this.videoFrameProcessorManager.isEnabled()) {
            this.videoFrameProcessorManager.flush();
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public void maybeNotifyRenderedFirstFrame() {
        this.renderedFirstFrameAfterEnable = true;
        if (!this.renderedFirstFrameAfterReset) {
            this.renderedFirstFrameAfterReset = true;
            this.eventDispatcher.renderedFirstFrame(this.displaySurface);
            this.haveReportedFirstFrameRenderedForCurrentSurface = true;
        }
    }

    /* access modifiers changed from: protected */
    public void onCodecError(Exception exc) {
        Log.e(TAG, "Video codec error", exc);
        this.eventDispatcher.videoCodecError(exc);
    }

    /* access modifiers changed from: protected */
    public void onCodecInitialized(String str, MediaCodecAdapter.Configuration configuration, long j10, long j11) {
        this.eventDispatcher.decoderInitialized(str, j10, j11);
        this.codecNeedsSetOutputSurfaceWorkaround = codecNeedsSetOutputSurfaceWorkaround(str);
        this.codecHandlesHdr10PlusOutOfBandMetadata = ((MediaCodecInfo) Assertions.checkNotNull(getCodecInfo())).isHdr10PlusOutOfBandMetadataSupported();
        if (Util.SDK_INT >= 23 && this.tunneling) {
            this.tunnelingOnFrameRenderedListener = new OnFrameRenderedListenerV23((MediaCodecAdapter) Assertions.checkNotNull(getCodec()));
        }
        this.videoFrameProcessorManager.onCodecInitialized(str);
    }

    /* access modifiers changed from: protected */
    public void onCodecReleased(String str) {
        this.eventDispatcher.decoderReleased(str);
    }

    /* access modifiers changed from: protected */
    public void onDisabled() {
        clearReportedVideoSize();
        clearRenderedFirstFrame();
        this.haveReportedFirstFrameRenderedForCurrentSurface = false;
        this.tunnelingOnFrameRenderedListener = null;
        try {
            super.onDisabled();
        } finally {
            this.eventDispatcher.disabled(this.decoderCounters);
            this.eventDispatcher.videoSizeChanged(VideoSize.UNKNOWN);
        }
    }

    /* access modifiers changed from: protected */
    public void onEnabled(boolean z10, boolean z11) throws ExoPlaybackException {
        boolean z12;
        super.onEnabled(z10, z11);
        boolean z13 = getConfiguration().tunneling;
        if (!z13 || this.tunnelingAudioSessionId != 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        Assertions.checkState(z12);
        if (this.tunneling != z13) {
            this.tunneling = z13;
            releaseCodec();
        }
        this.eventDispatcher.enabled(this.decoderCounters);
        this.mayRenderFirstFrameAfterEnableIfNotStarted = z11;
        this.renderedFirstFrameAfterEnable = false;
    }

    /* access modifiers changed from: protected */
    @Nullable
    public DecoderReuseEvaluation onInputFormatChanged(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation onInputFormatChanged = super.onInputFormatChanged(formatHolder);
        this.eventDispatcher.inputFormatChanged(formatHolder.format, onInputFormatChanged);
        return onInputFormatChanged;
    }

    /* access modifiers changed from: protected */
    public void onOutputFormatChanged(Format format, @Nullable MediaFormat mediaFormat) {
        int i10;
        int i11;
        boolean z10;
        int i12;
        int i13;
        MediaCodecAdapter codec = getCodec();
        if (codec != null) {
            codec.setVideoScalingMode(this.scalingMode);
        }
        int i14 = 0;
        if (this.tunneling) {
            i10 = format.width;
            i11 = format.height;
        } else {
            Assertions.checkNotNull(mediaFormat);
            if (!mediaFormat.containsKey(KEY_CROP_RIGHT) || !mediaFormat.containsKey(KEY_CROP_LEFT) || !mediaFormat.containsKey(KEY_CROP_BOTTOM) || !mediaFormat.containsKey(KEY_CROP_TOP)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                i12 = (mediaFormat.getInteger(KEY_CROP_RIGHT) - mediaFormat.getInteger(KEY_CROP_LEFT)) + 1;
            } else {
                i12 = mediaFormat.getInteger("width");
            }
            if (z10) {
                i13 = (mediaFormat.getInteger(KEY_CROP_BOTTOM) - mediaFormat.getInteger(KEY_CROP_TOP)) + 1;
            } else {
                i13 = mediaFormat.getInteger("height");
            }
            int i15 = i12;
            i11 = i13;
            i10 = i15;
        }
        float f10 = format.pixelWidthHeightRatio;
        if (codecAppliesRotation()) {
            int i16 = format.rotationDegrees;
            if (i16 == 90 || i16 == 270) {
                f10 = 1.0f / f10;
                int i17 = i11;
                i11 = i10;
                i10 = i17;
            }
        } else if (!this.videoFrameProcessorManager.isEnabled()) {
            i14 = format.rotationDegrees;
        }
        this.decodedVideoSize = new VideoSize(i10, i11, i14, f10);
        this.frameReleaseHelper.onFormatChanged(format.frameRate);
        if (this.videoFrameProcessorManager.isEnabled()) {
            this.videoFrameProcessorManager.setInputFormat(format.buildUpon().setWidth(i10).setHeight(i11).setRotationDegrees(i14).setPixelWidthHeightRatio(f10).build());
        }
    }

    /* access modifiers changed from: protected */
    public void onPositionReset(long j10, boolean z10) throws ExoPlaybackException {
        super.onPositionReset(j10, z10);
        if (this.videoFrameProcessorManager.isEnabled()) {
            this.videoFrameProcessorManager.flush();
        }
        clearRenderedFirstFrame();
        this.frameReleaseHelper.onPositionReset();
        this.lastBufferPresentationTimeUs = C.TIME_UNSET;
        this.initialPositionUs = C.TIME_UNSET;
        this.consecutiveDroppedFrameCount = 0;
        if (z10) {
            setJoiningDeadlineMs();
        } else {
            this.joiningDeadlineMs = C.TIME_UNSET;
        }
    }

    /* access modifiers changed from: protected */
    public void onProcessedOutputBuffer(long j10) {
        super.onProcessedOutputBuffer(j10);
        if (!this.tunneling) {
            this.buffersInCodecCount--;
        }
    }

    /* access modifiers changed from: protected */
    public void onProcessedStreamChange() {
        super.onProcessedStreamChange();
        clearRenderedFirstFrame();
    }

    /* access modifiers changed from: protected */
    public void onProcessedTunneledBuffer(long j10) throws ExoPlaybackException {
        updateOutputFormatForTime(j10);
        maybeNotifyVideoSizeChanged(this.decodedVideoSize);
        this.decoderCounters.renderedOutputBufferCount++;
        maybeNotifyRenderedFirstFrame();
        onProcessedOutputBuffer(j10);
    }

    /* access modifiers changed from: protected */
    public void onQueueInputBuffer(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        boolean z10 = this.tunneling;
        if (!z10) {
            this.buffersInCodecCount++;
        }
        if (Util.SDK_INT < 23 && z10) {
            onProcessedTunneledBuffer(decoderInputBuffer.timeUs);
        }
    }

    /* access modifiers changed from: protected */
    public void onReadyToInitializeCodec(Format format) throws ExoPlaybackException {
        if (!this.videoFrameProcessorManager.isEnabled()) {
            this.videoFrameProcessorManager.maybeEnable(format, getOutputStreamOffsetUs());
        }
    }

    /* access modifiers changed from: protected */
    @TargetApi(17)
    public void onReset() {
        try {
            super.onReset();
        } finally {
            if (this.videoFrameProcessorManager.isEnabled()) {
                this.videoFrameProcessorManager.reset();
            }
            if (this.placeholderSurface != null) {
                releasePlaceholderSurface();
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onStarted() {
        super.onStarted();
        this.droppedFrames = 0;
        this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
        this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
        this.totalVideoFrameProcessingOffsetUs = 0;
        this.videoFrameProcessingOffsetCount = 0;
        this.frameReleaseHelper.onStarted();
    }

    /* access modifiers changed from: protected */
    public void onStopped() {
        this.joiningDeadlineMs = C.TIME_UNSET;
        maybeNotifyDroppedFrames();
        maybeNotifyVideoFrameProcessingOffset();
        this.frameReleaseHelper.onStopped();
        super.onStopped();
    }

    /* access modifiers changed from: protected */
    public boolean processOutputBuffer(long j10, long j11, @Nullable MediaCodecAdapter mediaCodecAdapter, @Nullable ByteBuffer byteBuffer, int i10, int i11, int i12, long j12, boolean z10, boolean z11, Format format) throws ExoPlaybackException {
        boolean z12;
        boolean z13;
        long j13 = j10;
        MediaCodecAdapter mediaCodecAdapter2 = mediaCodecAdapter;
        int i13 = i10;
        long j14 = j12;
        boolean z14 = z11;
        Format format2 = format;
        Assertions.checkNotNull(mediaCodecAdapter);
        if (this.initialPositionUs == C.TIME_UNSET) {
            this.initialPositionUs = j13;
        }
        if (j14 != this.lastBufferPresentationTimeUs) {
            if (!this.videoFrameProcessorManager.isEnabled()) {
                this.frameReleaseHelper.onNextFrame(j14);
            }
            this.lastBufferPresentationTimeUs = j14;
        }
        long outputStreamOffsetUs = j14 - getOutputStreamOffsetUs();
        if (!z10 || z14) {
            boolean z15 = false;
            if (getState() == 2) {
                z12 = true;
            } else {
                z12 = false;
            }
            long j15 = outputStreamOffsetUs;
            long calculateEarlyTimeUs = calculateEarlyTimeUs(j10, j11, SystemClock.elapsedRealtime() * 1000, j12, z12);
            if (this.displaySurface != this.placeholderSurface) {
                long j16 = j15;
                long j17 = j10;
                if (shouldForceRender(j17, calculateEarlyTimeUs)) {
                    if (!this.videoFrameProcessorManager.isEnabled()) {
                        Format format3 = format;
                        z15 = true;
                    } else if (!this.videoFrameProcessorManager.maybeRegisterFrame(format, j16, z14)) {
                        return false;
                    }
                    renderOutputBufferNow(mediaCodecAdapter, format, i10, j16, z15);
                    updateVideoFrameProcessingOffsetCounters(calculateEarlyTimeUs);
                    return true;
                }
                Format format4 = format;
                if (z12 && j17 != this.initialPositionUs) {
                    long nanoTime = System.nanoTime();
                    long adjustReleaseTime = this.frameReleaseHelper.adjustReleaseTime((calculateEarlyTimeUs * 1000) + nanoTime);
                    if (!this.videoFrameProcessorManager.isEnabled()) {
                        calculateEarlyTimeUs = (adjustReleaseTime - nanoTime) / 1000;
                    }
                    if (this.joiningDeadlineMs != C.TIME_UNSET) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z16 = z13;
                    long j18 = adjustReleaseTime;
                    long j19 = j16;
                    if (shouldDropBuffersToKeyframe(calculateEarlyTimeUs, j11, z11) && maybeDropBuffersToKeyframe(j17, z16)) {
                        return false;
                    }
                    if (shouldDropOutputBuffer(calculateEarlyTimeUs, j11, z11)) {
                        if (z16) {
                            skipOutputBuffer(mediaCodecAdapter2, i13, j19);
                        } else {
                            dropOutputBuffer(mediaCodecAdapter2, i13, j19);
                        }
                        updateVideoFrameProcessingOffsetCounters(calculateEarlyTimeUs);
                        return true;
                    }
                    long j20 = j19;
                    if (this.videoFrameProcessorManager.isEnabled()) {
                        this.videoFrameProcessorManager.releaseProcessedFrames(j17, j11);
                        if (!this.videoFrameProcessorManager.maybeRegisterFrame(format4, j20, z14)) {
                            return false;
                        }
                        renderOutputBufferNow(mediaCodecAdapter, format, i10, j20, false);
                        return true;
                    } else if (Util.SDK_INT < 21) {
                        long j21 = j18;
                        if (calculateEarlyTimeUs < 30000) {
                            if (calculateEarlyTimeUs > 11000) {
                                try {
                                    Thread.sleep((calculateEarlyTimeUs - RemoteData.DEFAULT_FOREGROUND_REFRESH_INTERVAL_MS) / 1000);
                                } catch (InterruptedException unused) {
                                    Thread.currentThread().interrupt();
                                    return false;
                                }
                            }
                            notifyFrameMetadataListener(j20, j21, format);
                            renderOutputBuffer(mediaCodecAdapter2, i13, j20);
                            updateVideoFrameProcessingOffsetCounters(calculateEarlyTimeUs);
                            return true;
                        }
                    } else if (calculateEarlyTimeUs < 50000) {
                        long j22 = j18;
                        if (j22 == this.lastFrameReleaseTimeNs) {
                            skipOutputBuffer(mediaCodecAdapter2, i13, j20);
                        } else {
                            notifyFrameMetadataListener(j20, j22, format);
                            renderOutputBufferV21(mediaCodecAdapter, i10, j20, j22);
                        }
                        updateVideoFrameProcessingOffsetCounters(calculateEarlyTimeUs);
                        this.lastFrameReleaseTimeNs = j22;
                        return true;
                    }
                }
                return false;
            } else if (!isBufferLate(calculateEarlyTimeUs)) {
                return false;
            } else {
                skipOutputBuffer(mediaCodecAdapter2, i13, j15);
                updateVideoFrameProcessingOffsetCounters(calculateEarlyTimeUs);
                return true;
            }
        } else {
            skipOutputBuffer(mediaCodecAdapter2, i13, outputStreamOffsetUs);
            return true;
        }
    }

    public void render(long j10, long j11) throws ExoPlaybackException {
        super.render(j10, j11);
        if (this.videoFrameProcessorManager.isEnabled()) {
            this.videoFrameProcessorManager.releaseProcessedFrames(j10, j11);
        }
    }

    /* access modifiers changed from: protected */
    public void renderOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, true);
        TraceUtil.endSection();
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        if (!this.videoFrameProcessorManager.isEnabled()) {
            this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
            maybeNotifyVideoSizeChanged(this.decodedVideoSize);
            maybeNotifyRenderedFirstFrame();
        }
    }

    /* access modifiers changed from: protected */
    @RequiresApi
    public void renderOutputBufferV21(MediaCodecAdapter mediaCodecAdapter, int i10, long j10, long j11) {
        TraceUtil.beginSection("releaseOutputBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, j11);
        TraceUtil.endSection();
        this.decoderCounters.renderedOutputBufferCount++;
        this.consecutiveDroppedFrameCount = 0;
        if (!this.videoFrameProcessorManager.isEnabled()) {
            this.lastRenderRealtimeUs = SystemClock.elapsedRealtime() * 1000;
            maybeNotifyVideoSizeChanged(this.decodedVideoSize);
            maybeNotifyRenderedFirstFrame();
        }
    }

    /* access modifiers changed from: protected */
    public void resetCodecStateForFlush() {
        super.resetCodecStateForFlush();
        this.buffersInCodecCount = 0;
    }

    /* access modifiers changed from: protected */
    @RequiresApi
    public void setOutputSurfaceV23(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.setOutputSurface(surface);
    }

    public void setPlaybackSpeed(float f10, float f11) throws ExoPlaybackException {
        super.setPlaybackSpeed(f10, f11);
        this.frameReleaseHelper.onPlaybackSpeed(f10);
    }

    /* access modifiers changed from: protected */
    public boolean shouldDropBuffersToKeyframe(long j10, long j11, boolean z10) {
        return isBufferVeryLate(j10) && !z10;
    }

    /* access modifiers changed from: protected */
    public boolean shouldDropOutputBuffer(long j10, long j11, boolean z10) {
        return isBufferLate(j10) && !z10;
    }

    /* access modifiers changed from: protected */
    public boolean shouldForceRenderOutputBuffer(long j10, long j11) {
        return isBufferLate(j10) && j11 > 100000;
    }

    /* access modifiers changed from: protected */
    public boolean shouldInitCodec(MediaCodecInfo mediaCodecInfo) {
        return this.displaySurface != null || shouldUsePlaceholderSurface(mediaCodecInfo);
    }

    /* access modifiers changed from: protected */
    public void skipOutputBuffer(MediaCodecAdapter mediaCodecAdapter, int i10, long j10) {
        TraceUtil.beginSection("skipVideoBuffer");
        mediaCodecAdapter.releaseOutputBuffer(i10, false);
        TraceUtil.endSection();
        this.decoderCounters.skippedOutputBufferCount++;
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0073  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x007c  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00a2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector r11, com.google.android.exoplayer2.Format r12) throws com.google.android.exoplayer2.mediacodec.MediaCodecUtil.DecoderQueryException {
        /*
            r10 = this;
            java.lang.String r0 = r12.sampleMimeType
            boolean r0 = com.google.android.exoplayer2.util.MimeTypes.isVideo(r0)
            r1 = 0
            if (r0 != 0) goto L_0x000e
            int r11 = com.google.android.exoplayer2.f3.c(r1)
            return r11
        L_0x000e:
            com.google.android.exoplayer2.drm.DrmInitData r0 = r12.drmInitData
            r2 = 1
            if (r0 == 0) goto L_0x0015
            r0 = 1
            goto L_0x0016
        L_0x0015:
            r0 = 0
        L_0x0016:
            android.content.Context r3 = r10.context
            java.util.List r3 = getDecoderInfos(r3, r11, r12, r0, r1)
            if (r0 == 0) goto L_0x002a
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x002a
            android.content.Context r3 = r10.context
            java.util.List r3 = getDecoderInfos(r3, r11, r12, r1, r1)
        L_0x002a:
            boolean r4 = r3.isEmpty()
            if (r4 == 0) goto L_0x0035
            int r11 = com.google.android.exoplayer2.f3.c(r2)
            return r11
        L_0x0035:
            boolean r4 = com.google.android.exoplayer2.mediacodec.MediaCodecRenderer.supportsFormatDrm(r12)
            if (r4 != 0) goto L_0x0041
            r11 = 2
            int r11 = com.google.android.exoplayer2.f3.c(r11)
            return r11
        L_0x0041:
            java.lang.Object r4 = r3.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r4 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r4
            boolean r5 = r4.isFormatSupported(r12)
            if (r5 != 0) goto L_0x0067
            r6 = 1
        L_0x004e:
            int r7 = r3.size()
            if (r6 >= r7) goto L_0x0067
            java.lang.Object r7 = r3.get(r6)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r7 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r7
            boolean r8 = r7.isFormatSupported(r12)
            if (r8 == 0) goto L_0x0064
            r4 = r7
            r3 = 0
            r5 = 1
            goto L_0x0068
        L_0x0064:
            int r6 = r6 + 1
            goto L_0x004e
        L_0x0067:
            r3 = 1
        L_0x0068:
            if (r5 == 0) goto L_0x006c
            r6 = 4
            goto L_0x006d
        L_0x006c:
            r6 = 3
        L_0x006d:
            boolean r7 = r4.isSeamlessAdaptationSupported(r12)
            if (r7 == 0) goto L_0x0076
            r7 = 16
            goto L_0x0078
        L_0x0076:
            r7 = 8
        L_0x0078:
            boolean r4 = r4.hardwareAccelerated
            if (r4 == 0) goto L_0x007f
            r4 = 64
            goto L_0x0080
        L_0x007f:
            r4 = 0
        L_0x0080:
            if (r3 == 0) goto L_0x0085
            r3 = 128(0x80, float:1.794E-43)
            goto L_0x0086
        L_0x0085:
            r3 = 0
        L_0x0086:
            int r8 = com.google.android.exoplayer2.util.Util.SDK_INT
            r9 = 26
            if (r8 < r9) goto L_0x00a0
            java.lang.String r8 = r12.sampleMimeType
            java.lang.String r9 = "video/dolby-vision"
            boolean r8 = r9.equals(r8)
            if (r8 == 0) goto L_0x00a0
            android.content.Context r8 = r10.context
            boolean r8 = com.google.android.exoplayer2.video.MediaCodecVideoRenderer.Api26.doesDisplaySupportDolbyVision(r8)
            if (r8 != 0) goto L_0x00a0
            r3 = 256(0x100, float:3.59E-43)
        L_0x00a0:
            if (r5 == 0) goto L_0x00c6
            android.content.Context r5 = r10.context
            java.util.List r11 = getDecoderInfos(r5, r11, r12, r0, r2)
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L_0x00c6
            java.util.List r11 = com.google.android.exoplayer2.mediacodec.MediaCodecUtil.getDecoderInfosSortedByFormatSupport(r11, r12)
            java.lang.Object r11 = r11.get(r1)
            com.google.android.exoplayer2.mediacodec.MediaCodecInfo r11 = (com.google.android.exoplayer2.mediacodec.MediaCodecInfo) r11
            boolean r0 = r11.isFormatSupported(r12)
            if (r0 == 0) goto L_0x00c6
            boolean r11 = r11.isSeamlessAdaptationSupported(r12)
            if (r11 == 0) goto L_0x00c6
            r1 = 32
        L_0x00c6:
            int r11 = com.google.android.exoplayer2.f3.e(r6, r7, r1, r4, r3)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.supportsFormat(com.google.android.exoplayer2.mediacodec.MediaCodecSelector, com.google.android.exoplayer2.Format):int");
    }

    /* access modifiers changed from: protected */
    public void updateDroppedBufferCounters(int i10, int i11) {
        DecoderCounters decoderCounters = this.decoderCounters;
        decoderCounters.droppedInputBufferCount += i10;
        int i12 = i10 + i11;
        decoderCounters.droppedBufferCount += i12;
        this.droppedFrames += i12;
        int i13 = this.consecutiveDroppedFrameCount + i12;
        this.consecutiveDroppedFrameCount = i13;
        decoderCounters.maxConsecutiveDroppedBufferCount = Math.max(i13, decoderCounters.maxConsecutiveDroppedBufferCount);
        int i14 = this.maxDroppedFramesToNotify;
        if (i14 > 0 && this.droppedFrames >= i14) {
            maybeNotifyDroppedFrames();
        }
    }

    /* access modifiers changed from: protected */
    public void updateVideoFrameProcessingOffsetCounters(long j10) {
        this.decoderCounters.addVideoFrameProcessingOffset(j10);
        this.totalVideoFrameProcessingOffsetUs += j10;
        this.videoFrameProcessingOffsetCount++;
    }

    public MediaCodecVideoRenderer(Context context2, MediaCodecSelector mediaCodecSelector, long j10) {
        this(context2, mediaCodecSelector, j10, (Handler) null, (VideoRendererEventListener) null, 0);
    }

    public MediaCodecVideoRenderer(Context context2, MediaCodecSelector mediaCodecSelector, long j10, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context2, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j10, false, handler, videoRendererEventListener, i10, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context2, MediaCodecSelector mediaCodecSelector, long j10, boolean z10, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context2, MediaCodecAdapter.Factory.DEFAULT, mediaCodecSelector, j10, z10, handler, videoRendererEventListener, i10, 30.0f);
    }

    private static List<MediaCodecInfo> getDecoderInfos(Context context2, MediaCodecSelector mediaCodecSelector, Format format, boolean z10, boolean z11) throws MediaCodecUtil.DecoderQueryException {
        String str = format.sampleMimeType;
        if (str == null) {
            return ImmutableList.of();
        }
        if (Util.SDK_INT >= 26 && MimeTypes.VIDEO_DOLBY_VISION.equals(str) && !Api26.doesDisplaySupportDolbyVision(context2)) {
            List<MediaCodecInfo> alternativeDecoderInfos = MediaCodecUtil.getAlternativeDecoderInfos(mediaCodecSelector, format, z10, z11);
            if (!alternativeDecoderInfos.isEmpty()) {
                return alternativeDecoderInfos;
            }
        }
        return MediaCodecUtil.getDecoderInfosSoftMatch(mediaCodecSelector, format, z10, z11);
    }

    public MediaCodecVideoRenderer(Context context2, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j10, boolean z10, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10) {
        this(context2, factory, mediaCodecSelector, j10, z10, handler, videoRendererEventListener, i10, 30.0f);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MediaCodecVideoRenderer(Context context2, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j10, boolean z10, @Nullable Handler handler, @Nullable VideoRendererEventListener videoRendererEventListener, int i10, float f10) {
        super(2, factory, mediaCodecSelector, z10, f10);
        this.allowedJoiningTimeMs = j10;
        this.maxDroppedFramesToNotify = i10;
        Context applicationContext = context2.getApplicationContext();
        this.context = applicationContext;
        VideoFrameReleaseHelper videoFrameReleaseHelper = new VideoFrameReleaseHelper(applicationContext);
        this.frameReleaseHelper = videoFrameReleaseHelper;
        Handler handler2 = handler;
        VideoRendererEventListener videoRendererEventListener2 = videoRendererEventListener;
        this.eventDispatcher = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.videoFrameProcessorManager = new VideoFrameProcessorManager(videoFrameReleaseHelper, this);
        this.deviceNeedsNoPostProcessWorkaround = deviceNeedsNoPostProcessWorkaround();
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.scalingMode = 1;
        this.decodedVideoSize = VideoSize.UNKNOWN;
        this.tunnelingAudioSessionId = 0;
        clearReportedVideoSize();
    }
}
