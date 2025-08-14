package io.agora.rtc.gl;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.HandlerThread;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.internal.ATrace;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;

public class TextureBufferPool {
    /* access modifiers changed from: private */
    public static final String TAG = "TextureBufferPool";
    private static final boolean VERBOSE = false;
    private static final AtomicInteger nextSeq = new AtomicInteger(0);
    private final GlRectDrawer drawer;
    private int dropCount;
    private final EglBase eglBase;
    private final EglBase.Context eglContext;
    private final int glPixelFormat;
    /* access modifiers changed from: private */
    public final Handler handler;
    /* access modifiers changed from: private */
    public boolean isQuitting;
    private final int keepBufferCnt;
    private final int maxBufferCnt;
    /* access modifiers changed from: private */
    public final String name;
    private final boolean ownGlThread;
    private final boolean shrinkPool;
    private final ArrayList<TextureInfo> textureInfoList;
    private final YuvConverter yuvConverter;

    /* renamed from: io.agora.rtc.gl.TextureBufferPool$5  reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                io.agora.rtc.gl.VideoFrame$TextureBuffer$Type[] r0 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type = r0
                io.agora.rtc.gl.VideoFrame$TextureBuffer$Type r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.OES     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = $SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type     // Catch:{ NoSuchFieldError -> 0x001d }
                io.agora.rtc.gl.VideoFrame$TextureBuffer$Type r1 = io.agora.rtc.gl.VideoFrame.TextureBuffer.Type.RGB     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.gl.TextureBufferPool.AnonymousClass5.<clinit>():void");
        }
    }

    private static class TextureInfo {
        int frameBufferId;
        int height = 0;
        boolean inUse = false;
        boolean specified = false;
        int textureId;
        int width = 0;

        public TextureInfo(int i10, int i11) {
            this.textureId = i10;
            this.frameBufferId = i11;
        }

        public String toString() {
            return "TextureInfo{textureId=" + this.textureId + ", frameBufferId=" + this.frameBufferId + ", inUse=" + this.inUse + ", specified=" + this.specified + ", width=" + this.width + ", height=" + this.height + '}';
        }
    }

    private TextureInfo acquireTextureFramebuffer() {
        TextureInfo textureInfo;
        Iterator<TextureInfo> it = this.textureInfoList.iterator();
        while (true) {
            if (!it.hasNext()) {
                textureInfo = null;
                break;
            }
            textureInfo = it.next();
            if (!textureInfo.inUse) {
                break;
            }
        }
        if (textureInfo == null) {
            if (this.textureInfoList.size() >= this.maxBufferCnt) {
                int i10 = this.dropCount + 1;
                this.dropCount = i10;
                ATrace.traceCounter("Drop@TexPool", i10);
                return null;
            }
            int generateTexture = GlUtil.generateTexture(3553);
            int[] iArr = new int[1];
            GLES20.glGenFramebuffers(1, iArr, 0);
            TextureInfo textureInfo2 = new TextureInfo(generateTexture, iArr[0]);
            this.textureInfoList.add(textureInfo2);
            textureInfo = textureInfo2;
        }
        textureInfo.inUse = true;
        return textureInfo;
    }

    public static VideoFrame.TextureBuffer.Type agoraFrameTypeToTextureBufferType(int i10) {
        return i10 == 11 ? VideoFrame.TextureBuffer.Type.OES : VideoFrame.TextureBuffer.Type.RGB;
    }

    public static TextureBufferPool create(final String str, final EglBase.Context context, final int i10) {
        HandlerThread handlerThread = new HandlerThread(str);
        handlerThread.start();
        final Handler handler2 = new Handler(handlerThread.getLooper());
        return (TextureBufferPool) ThreadUtils.invokeAtFrontUninterruptibly(handler2, new Callable<TextureBufferPool>() {
            public TextureBufferPool call() {
                EglBase create;
                try {
                    create = EglBase.create(context, EglBase.CONFIG_PIXEL_BUFFER);
                    create.createDummyPbufferSurface();
                    create.makeCurrent();
                    return new TextureBufferPool(str, i10, 6408, handler2, true, create, (YuvConverter) null);
                } catch (RuntimeException e10) {
                    String access$000 = TextureBufferPool.TAG;
                    Logging.e(access$000, str + " failed to create pbufferSurface!!");
                    create.release();
                    handler2.getLooper().quit();
                    throw e10;
                } catch (RuntimeException e11) {
                    String access$0002 = TextureBufferPool.TAG;
                    Logging.e(access$0002, str + " create failure", e11);
                    return null;
                }
            }
        });
    }

    public static TextureBufferPool createWithinGlThread(String str, int i10, int i11, Handler handler2, EglBase eglBase2, YuvConverter yuvConverter2) {
        return new TextureBufferPool(str, i10, i11, handler2, false, eglBase2, yuvConverter2);
    }

    /* access modifiers changed from: private */
    public VideoFrame.TextureBuffer doTextureCopy(int i10, VideoFrame.TextureBuffer.Type type, int i11, int i12, Matrix matrix, Runnable runnable) {
        final TextureInfo acquireTextureFramebuffer = acquireTextureFramebuffer();
        if (acquireTextureFramebuffer == null) {
            return null;
        }
        ATrace.beginSection("setupTextureFrameBuffer");
        boolean z10 = setupTextureFrameBuffer(acquireTextureFramebuffer, i11, i12);
        ATrace.endSection();
        if (!z10) {
            releaseTextureFramebuffer(acquireTextureFramebuffer);
            return null;
        }
        GLES20.glBindFramebuffer(36160, acquireTextureFramebuffer.frameBufferId);
        ATrace.beginSection("drawTexture");
        drawTexture(i10, type, i11, i12);
        ATrace.endSection();
        ATrace.beginSection("flush");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glUseProgram(0);
        GLES20.glFlush();
        ATrace.endSection();
        final Runnable runnable2 = runnable;
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(this.eglContext, i11, i12, VideoFrame.TextureBuffer.Type.RGB, acquireTextureFramebuffer.textureId, matrix, this.handler, this.yuvConverter, new Runnable() {
            public void run() {
                TextureBufferPool.this.handler.post(new Runnable() {
                    public void run() {
                        AnonymousClass4 r02 = AnonymousClass4.this;
                        TextureBufferPool.this.releaseTextureFramebuffer(acquireTextureFramebuffer);
                        if (TextureBufferPool.this.isQuitting && !TextureBufferPool.this.anyTextureInUse()) {
                            String access$000 = TextureBufferPool.TAG;
                            Logging.i(access$000, TextureBufferPool.this.name + " ready to release since no buffer in flight");
                            TextureBufferPool.this.release();
                        }
                        Runnable runnable = runnable2;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                });
            }
        }, nextSeq.getAndIncrement());
        final VideoFrame.TextureBuffer[] textureBufferArr = {textureBufferImpl};
        return textureBufferImpl;
    }

    private void drawTexture(int i10, VideoFrame.TextureBuffer.Type type, int i11, int i12) {
        GLES20.glClear(16384);
        int i13 = AnonymousClass5.$SwitchMap$io$agora$rtc$gl$VideoFrame$TextureBuffer$Type[type.ordinal()];
        if (i13 == 1) {
            this.drawer.drawOes(i10, GlUtil.IDENTITY_MATRIX, i11, i12, 0, 0, i11, i12);
        } else if (i13 == 2) {
            this.drawer.drawRgb(i10, GlUtil.IDENTITY_MATRIX, i11, i12, 0, 0, i11, i12);
        } else {
            throw new RuntimeException("Unknown texture type.");
        }
        GlUtil.checkNoGLES2Error("TextureBufferPool.drawFrameBuffer");
    }

    public static VideoFrame.TextureBuffer makeTextureBuffer(EglBase.Context context, int i10, int i11, int i12, int i13, float[] fArr, Handler handler2, YuvConverter yuvConverter2, Runnable runnable) {
        Matrix matrix;
        EglBase.Context context2;
        if (fArr == null) {
            matrix = new Matrix();
        } else {
            matrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
        }
        Matrix matrix2 = matrix;
        if (context == null) {
            context2 = EglBase.getCurrentContext();
        } else {
            context2 = context;
        }
        return new TextureBufferImpl(context2, i12, i13, agoraFrameTypeToTextureBufferType(i10), i11, matrix2, handler2, yuvConverter2, runnable, nextSeq.getAndIncrement());
    }

    /* access modifiers changed from: private */
    public void release() {
        String str = TAG;
        Logging.i(str, this.name + " release()");
        if (!this.textureInfoList.isEmpty()) {
            int size = this.textureInfoList.size();
            int[] iArr = new int[size];
            int[] iArr2 = new int[size];
            for (int i10 = 0; i10 < size; i10++) {
                TextureInfo textureInfo = this.textureInfoList.get(i10);
                iArr[i10] = textureInfo.textureId;
                iArr2[i10] = textureInfo.frameBufferId;
            }
            String str2 = TAG;
            Logging.d(str2, this.name + ": delete textures " + Arrays.toString(iArr));
            GLES20.glDeleteTextures(size, iArr, 0);
            GLES20.glDeleteFramebuffers(1, iArr2, 0);
            this.textureInfoList.clear();
        }
        this.drawer.release();
        if (this.ownGlThread) {
            EglBase eglBase2 = this.eglBase;
            if (eglBase2 != null) {
                eglBase2.release();
            }
            this.handler.getLooper().quit();
        }
    }

    /* access modifiers changed from: private */
    public void releaseTextureFramebuffer(TextureInfo textureInfo) {
        textureInfo.inUse = false;
        int indexOf = this.textureInfoList.indexOf(textureInfo);
        if (indexOf < 0) {
            Logging.e(TAG, "texture info not found!");
        } else if (indexOf >= this.keepBufferCnt) {
            GLES20.glDeleteTextures(1, new int[]{textureInfo.textureId}, 0);
            GLES20.glDeleteFramebuffers(1, new int[]{textureInfo.frameBufferId}, 0);
            this.textureInfoList.remove(indexOf);
        }
    }

    private boolean setupTextureFrameBuffer(TextureInfo textureInfo, int i10, int i11) {
        TextureInfo textureInfo2 = textureInfo;
        int i12 = i10;
        int i13 = i11;
        if (i12 <= 0 || i13 <= 0) {
            String str = TAG;
            Logging.w(str, "Invalid size: " + i12 + "x" + i13);
            return false;
        } else if (textureInfo2.specified && textureInfo2.width == i12 && textureInfo2.height == i13) {
            return true;
        } else {
            GLES20.glActiveTexture(33984);
            GLES20.glBindTexture(3553, textureInfo2.textureId);
            ATrace.beginSection("glTexImage2D");
            int i14 = this.glPixelFormat;
            GLES20.glTexImage2D(3553, 0, i14, i10, i11, 0, i14, 5121, (Buffer) null);
            ATrace.endSection();
            GlUtil.checkNoGLES2Error("TextureBufferPool.glTexImage2D");
            GLES20.glBindTexture(3553, 0);
            GLES20.glBindFramebuffer(36160, textureInfo2.frameBufferId);
            ATrace.beginSection("glFramebufferTexture2D");
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureInfo2.textureId, 0);
            ATrace.endSection();
            int glCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            GLES20.glBindFramebuffer(36160, 0);
            if (glCheckFramebufferStatus != 36053) {
                String str2 = TAG;
                Logging.w(str2, "Framebuffer not complete, status: " + glCheckFramebufferStatus);
                return false;
            }
            textureInfo2.specified = true;
            textureInfo2.width = i12;
            textureInfo2.height = i13;
            return true;
        }
    }

    /* access modifiers changed from: package-private */
    public boolean anyTextureInUse() {
        Iterator<TextureInfo> it = this.textureInfoList.iterator();
        while (it.hasNext()) {
            if (it.next().inUse) {
                return true;
            }
        }
        return false;
    }

    public void dispose() {
        String str = TAG;
        Logging.i(str, this.name + " dispose()");
        ThreadUtils.invokeAtFrontUninterruptibly(this.handler, (Runnable) new Runnable() {
            public void run() {
                boolean unused = TextureBufferPool.this.isQuitting = true;
                if (!TextureBufferPool.this.anyTextureInUse()) {
                    String access$000 = TextureBufferPool.TAG;
                    Logging.i(access$000, TextureBufferPool.this.name + " ready to release since no more buffer in flight");
                    TextureBufferPool.this.release();
                }
            }
        });
    }

    public VideoFrame.TextureBuffer textureCopy(VideoFrame.TextureBuffer textureBuffer, Runnable runnable) {
        if (textureBuffer == null) {
            return null;
        }
        return textureCopy(textureBuffer.getTextureId(), textureBuffer.getType(), textureBuffer.getWidth(), textureBuffer.getHeight(), textureBuffer.getTransformMatrix(), runnable);
    }

    private TextureBufferPool(String str, int i10, int i11, Handler handler2, boolean z10, EglBase eglBase2, YuvConverter yuvConverter2) {
        this.shrinkPool = true;
        this.textureInfoList = new ArrayList<>();
        this.isQuitting = false;
        this.dropCount = 0;
        String str2 = TAG;
        Logging.i(str2, str + " init buffer pool, ownGlThread: " + z10 + " cnt: " + i10);
        this.name = str;
        int max = Math.max(i10, 1);
        this.maxBufferCnt = max;
        this.keepBufferCnt = Math.min(max, 3);
        this.glPixelFormat = i11;
        this.handler = handler2;
        this.ownGlThread = z10;
        this.eglBase = eglBase2;
        this.yuvConverter = yuvConverter2 == null ? new YuvConverter() : yuvConverter2;
        this.eglContext = eglBase2.getEglBaseContext();
        this.drawer = new GlRectDrawer();
    }

    public VideoFrame.TextureBuffer textureCopy(int i10, VideoFrame.TextureBuffer.Type type, int i11, int i12, Matrix matrix, Runnable runnable) {
        final int i13 = i10;
        final VideoFrame.TextureBuffer.Type type2 = type;
        final int i14 = i11;
        final int i15 = i12;
        final Matrix matrix2 = matrix;
        final Runnable runnable2 = runnable;
        return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.handler, new Callable<VideoFrame.TextureBuffer>() {
            public VideoFrame.TextureBuffer call() throws Exception {
                return TextureBufferPool.this.doTextureCopy(i13, type2, i14, i15, matrix2, runnable2);
            }
        });
    }
}
