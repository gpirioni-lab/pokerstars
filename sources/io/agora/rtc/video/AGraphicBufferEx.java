package io.agora.rtc.video;

import android.graphics.Matrix;
import android.os.Build;
import android.os.Handler;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.gl.YuvConverter;
import io.agora.rtc.utils.ThreadUtils;
import java.util.concurrent.Callable;

public class AGraphicBufferEx implements VideoFrame.TextureBuffer {
    private final EglBase.Context eglContext;
    private int height;

    /* renamed from: id  reason: collision with root package name */
    private final int f38865id;
    /* access modifiers changed from: private */
    public long mHandler;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;
    private final Handler toI420Handler;
    private Matrix transformMatrix;
    private final VideoFrame.TextureBuffer.Type type;
    private int width;

    public AGraphicBufferEx(EglBase.Context context, int i10, int i11, Handler handler, int i12, Matrix matrix, Runnable runnable) {
        this.eglContext = context;
        this.width = i10;
        this.height = i11;
        this.type = VideoFrame.TextureBuffer.Type.OES;
        this.f38865id = i12;
        this.transformMatrix = matrix;
        this.toI420Handler = handler;
        this.releaseCallback = runnable;
        this.refCount = 1;
        this.mHandler = initHardwareBuffer(i10, i11, i12);
    }

    private native byte[] getBuffer(long j10);

    private native int getTextureId(long j10);

    private native long initHardwareBuffer(int i10, int i11, int i12);

    /* access modifiers changed from: private */
    public native boolean isValid(long j10);

    private native void releaseHardwareBuffer(long j10);

    private native void setBuffer(long j10, byte[] bArr);

    public VideoFrame.TextureBuffer applyTransformMatrix(Matrix matrix, int i10, int i11) {
        Matrix matrix2 = new Matrix(this.transformMatrix);
        matrix2.preConcat(matrix);
        this.transformMatrix = matrix2;
        this.width = i10;
        this.height = i11;
        return this;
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

    public byte[] getBuffer() {
        return getBuffer(this.mHandler);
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
        return ((Long) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new Callable<Long>() {
            public Long call() throws Exception {
                return Long.valueOf(AGraphicBufferEx.this.mHandler);
            }
        })).longValue();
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
        return 0;
    }

    public int getTextureId() {
        return getTextureId(this.mHandler);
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
        return null;
    }

    public String infoString() {
        return toString();
    }

    public boolean isNativeBufferSupported() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public boolean isValidNativeBuffer() {
        return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(this.toI420Handler, new Callable<Boolean>() {
            public Boolean call() throws Exception {
                AGraphicBufferEx aGraphicBufferEx = AGraphicBufferEx.this;
                return Boolean.valueOf(aGraphicBufferEx.isValid(aGraphicBufferEx.mHandler));
            }
        })).booleanValue();
    }

    public void release() {
        Runnable runnable;
        synchronized (this.refCountLock) {
            int i10 = this.refCount - 1;
            this.refCount = i10;
            if (i10 == 0 && (runnable = this.releaseCallback) != null) {
                runnable.run();
            }
        }
    }

    public void releaseNativeBuffer() {
        releaseHardwareBuffer(this.mHandler);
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

    public void setBuffer(byte[] bArr) {
        setBuffer(this.mHandler, bArr);
    }

    public VideoFrame.TextureBuffer toAGraphicBufferEx() {
        return this;
    }

    public VideoFrame.I420Buffer toI420() {
        return null;
    }

    public String toString() {
        return "AGraphicBufferEx{eglContext=" + this.eglContext + ", width=" + this.width + ", height=" + this.height + ", type=" + this.type + ", id=" + this.f38865id + ", transformMatrix=" + this.transformMatrix + ", toI420Handler=" + this.toI420Handler + ", releaseCallback=" + this.releaseCallback + ", refCountLock=" + this.refCountLock + ", refCount=" + this.refCount + ", mHandler=" + this.mHandler + '}';
    }

    public VideoFrame.TextureBuffer toTextureBuffer() {
        return this;
    }
}
