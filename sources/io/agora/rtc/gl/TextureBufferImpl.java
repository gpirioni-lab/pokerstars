package io.agora.rtc.gl;

import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.utils.ThreadUtils;
import io.agora.rtc.video.AGraphicBufferEx;
import java.util.concurrent.Callable;

public class TextureBufferImpl implements VideoFrame.TextureBuffer {
    private static final boolean VERBOSE = false;
    private AGraphicBufferEx aGraphicBufferEx;
    private final EglBase.Context eglContext;
    private final int height;

    /* renamed from: id  reason: collision with root package name */
    private final int f38854id;
    private int oesTextureId;
    private int refCount;
    private final Object refCountLock;
    private final Runnable releaseCallback;
    private final int sequence;
    private TextureConverter textureConverter;
    private final Handler toI420Handler;
    private final Matrix transformMatrix;
    private final VideoFrame.TextureBuffer.Type type;
    private final int width;
    /* access modifiers changed from: private */
    public final YuvConverter yuvConverter;

    public TextureBufferImpl(EglBase.Context context, int i10, int i11, VideoFrame.TextureBuffer.Type type2, int i12, Matrix matrix, Handler handler, YuvConverter yuvConverter2, Runnable runnable, int i13) {
        this.refCountLock = new Object();
        this.eglContext = context;
        this.width = i10;
        this.height = i11;
        this.type = type2;
        this.f38854id = i12;
        this.transformMatrix = matrix;
        this.toI420Handler = handler;
        this.yuvConverter = yuvConverter2;
        this.releaseCallback = runnable;
        this.refCount = 1;
        this.oesTextureId = -1;
        this.sequence = i13;
    }

    /* access modifiers changed from: private */
    public AGraphicBufferEx copyToAGraphicBufferEx() {
        int i10;
        int i11;
        if (getType() == VideoFrame.TextureBuffer.Type.OES) {
            i11 = 36197;
            i10 = 0;
        } else {
            i11 = 3553;
            i10 = 1;
        }
        if (this.textureConverter == null) {
            this.textureConverter = new TextureConverter(getTextureId(), i11, i10);
        }
        if (this.oesTextureId < 0) {
            this.oesTextureId = this.textureConverter.getOneTexture(36197);
        }
        if (this.aGraphicBufferEx == null) {
            this.aGraphicBufferEx = new AGraphicBufferEx(getEglBaseContext(), getWidth(), getHeight(), this.toI420Handler, this.oesTextureId, getTransformMatrix(), this.releaseCallback);
        }
        this.textureConverter.convert(36197, this.oesTextureId);
        return this.aGraphicBufferEx;
    }

    private void releaseAGraphicBufferEx() {
        TextureConverter textureConverter2 = this.textureConverter;
        if (textureConverter2 != null) {
            textureConverter2.release();
            this.textureConverter = null;
        }
        AGraphicBufferEx aGraphicBufferEx2 = this.aGraphicBufferEx;
        if (aGraphicBufferEx2 != null) {
            aGraphicBufferEx2.releaseNativeBuffer();
            this.aGraphicBufferEx = null;
        }
    }

    public VideoFrame.TextureBuffer applyTransformMatrix(Matrix matrix, int i10, int i11) {
        Matrix matrix2 = new Matrix(this.transformMatrix);
        matrix2.preConcat(matrix);
        retain();
        return new TextureBufferImpl(this.eglContext, i10, i11, this.type, this.f38854id, matrix2, this.toI420Handler, this.yuvConverter, new Runnable() {
            public void run() {
                TextureBufferImpl.this.release();
            }
        }, this.sequence);
    }

    public VideoFrame.Buffer cropAndScale(int i10, int i11, int i12, int i13, int i14, int i15) {
        Matrix matrix = new Matrix();
        int i16 = this.height;
        matrix.preTranslate(((float) i10) / ((float) this.width), ((float) (i16 - (i11 + i13))) / ((float) i16));
        matrix.preScale(((float) i12) / ((float) this.width), ((float) i13) / ((float) this.height));
        return applyTransformMatrix(matrix, i14, i15);
    }

    public VideoFrame.TextureBuffer flip(boolean z10) {
        float[] fArr;
        if (z10) {
            fArr = RendererCommon.verticalFlipMatrix();
        } else {
            fArr = RendererCommon.horizontalFlipMatrix();
        }
        return applyTransformMatrix(RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this.width, this.height);
    }

    public EglBase.Context getEglBaseContext() {
        return this.eglContext;
    }

    public int getEglType() {
        return this.eglContext.getEglType();
    }

    public float[] getGlTransformMatrix() {
        return RendererCommon.convertMatrixFromAndroidGraphicsMatrix(this.transformMatrix);
    }

    public int getHeight() {
        return this.height;
    }

    public long getNativeBuffer() {
        return 0;
    }

    public long getNativeEglContext() {
        EglBase.Context context = this.eglContext;
        if (context != null) {
            return context.getNativeEglContext();
        }
        return 0;
    }

    public Object getRealEglContext() {
        return this.eglContext.getRealEglContext();
    }

    public int getSequence() {
        return this.sequence;
    }

    public int getTextureId() {
        return this.f38854id;
    }

    public int getTextureType() {
        return this.type == VideoFrame.TextureBuffer.Type.OES ? 11 : 10;
    }

    public Handler getToI420Handler() {
        return this.toI420Handler;
    }

    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public YuvConverter getYuvConverter() {
        return this.yuvConverter;
    }

    public String infoString() {
        return toString();
    }

    public boolean isNativeBufferSupported() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public boolean isValidNativeBuffer() {
        return false;
    }

    public void release() {
        synchronized (this.refCountLock) {
            int i10 = this.refCount - 1;
            this.refCount = i10;
            if (i10 == 0 && this.releaseCallback != null) {
                releaseAGraphicBufferEx();
                this.releaseCallback.run();
            }
        }
    }

    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    public VideoFrame.TextureBuffer rotate(int i10) {
        boolean z10;
        int i11;
        int i12;
        if (i10 == 90 || i10 == 270) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = this.height;
        } else {
            i11 = this.width;
        }
        if (z10) {
            i12 = this.width;
        } else {
            i12 = this.height;
        }
        Matrix matrix = new Matrix();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preRotate((float) i10);
        matrix.preTranslate(-0.5f, -0.5f);
        return applyTransformMatrix(matrix, i11, i12);
    }

    public VideoFrame.TextureBuffer toAGraphicBufferEx() {
        if (isNativeBufferSupported()) {
            return (VideoFrame.TextureBuffer) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new Callable<VideoFrame.TextureBuffer>() {
                public VideoFrame.TextureBuffer call() throws Exception {
                    return TextureBufferImpl.this.copyToAGraphicBufferEx();
                }
            });
        }
        throw new IllegalStateException("mini api level 26 is needed, curr: " + Build.VERSION.SDK_INT);
    }

    public VideoFrame.I420Buffer toI420() {
        return (VideoFrame.I420Buffer) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new Callable<VideoFrame.I420Buffer>() {
            public VideoFrame.I420Buffer call() throws Exception {
                return TextureBufferImpl.this.yuvConverter.convert(TextureBufferImpl.this);
            }
        });
    }

    public String toString() {
        return "TextureBufferImpl{eglContext=" + this.eglContext + ", " + this.width + "x" + this.height + ", type=" + this.type + ", seq=" + this.sequence + ", id=" + this.f38854id + ", refCount=" + this.refCount + '}';
    }

    public VideoFrame.TextureBuffer toTextureBuffer() {
        return this;
    }

    public TextureBufferImpl(EglBase.Context context, int i10, int i11, VideoFrame.TextureBuffer.Type type2, int i12, Matrix matrix, Handler handler, YuvConverter yuvConverter2, Runnable runnable) {
        this(context, i10, i11, type2, i12, matrix, handler, yuvConverter2, runnable, -1);
    }
}
