package io.agora.rtc.mediaio;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.EglRenderer;
import io.agora.rtc.gl.GlRectDrawer;
import io.agora.rtc.gl.JavaI420Buffer;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.RgbaBuffer;
import io.agora.rtc.gl.TextureBufferImpl;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.gl.YuvConverter;
import io.agora.rtc.mediaio.MediaIO;
import io.agora.rtc.utils.ThreadUtils;
import java.nio.ByteBuffer;
import java.util.concurrent.CountDownLatch;

public class BaseVideoRenderer implements SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    private static final String ERROR_EGL = "Only one egl surface allowed";
    private static final String TAG = BaseVideoRenderer.class.getSimpleName();
    private final EglRenderer eglRenderer;
    private int mBufferType = -1;
    private boolean mHasEglSurface = false;
    private int mPixelFormat = -1;
    private boolean mStarted = false;
    private Surface mSurface;
    private SurfaceTexture mSurfaceTexture;
    private TextureView.SurfaceTextureListener mSurfaceTextureListener;
    private SurfaceView mSurfaceView;
    private SurfaceHolder.Callback mSurfaceViewListener;
    private TextureView mTextureView;

    public BaseVideoRenderer(String str) {
        this.eglRenderer = new EglRenderer(str);
    }

    /* access modifiers changed from: private */
    public void releaseBuffer(ByteBuffer byteBuffer) {
    }

    private void rendI420Frame(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, long j10) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.get(bArr, 0, remaining);
            JavaI420Buffer createYUV = JavaI420Buffer.createYUV(bArr, i11, i12);
            if (createYUV != null) {
                VideoFrame videoFrame = new VideoFrame(createYUV, i13, j10);
                this.eglRenderer.renderFrame(videoFrame);
                videoFrame.release();
            }
        }
    }

    private void rendRGBAFrame(final ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, long j10) {
        if (byteBuffer != null) {
            VideoFrame videoFrame = new VideoFrame(new RgbaBuffer(byteBuffer, i11, i12, new Runnable() {
                public void run() {
                    BaseVideoRenderer.this.releaseBuffer(byteBuffer);
                }
            }), i13, j10);
            this.eglRenderer.renderFrame(videoFrame);
            videoFrame.release();
        }
    }

    private void rendTextureFrame(int i10, VideoFrame.TextureBuffer.Type type, int i11, int i12, int i13, long j10, float[] fArr) {
        int i14 = i11;
        int i15 = i12;
        VideoFrame.TextureBuffer.Type type2 = type;
        int i16 = i10;
        VideoFrame videoFrame = new VideoFrame(new TextureBufferImpl(this.eglRenderer.getEglContext(), i14, i15, type2, i16, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), (Handler) null, (YuvConverter) null, new Runnable() {
            public void run() {
            }
        }), i13, j10);
        this.eglRenderer.renderFrame(videoFrame);
        videoFrame.release();
    }

    public void consume(int i10, int i11, int i12, int i13, int i14, long j10, float[] fArr) {
        VideoFrame.TextureBuffer.Type type;
        int i15 = i11;
        if (this.mStarted) {
            if (i15 == 11) {
                type = VideoFrame.TextureBuffer.Type.OES;
            } else if (i15 == 10) {
                type = VideoFrame.TextureBuffer.Type.RGB;
            } else {
                return;
            }
            rendTextureFrame(i10, type, i12, i13, i14, j10, fArr);
        }
    }

    public int getBufferType() {
        int i10 = this.mBufferType;
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalArgumentException("Buffer type is not set");
    }

    public long getEGLContextHandle() {
        return this.eglRenderer.getEglContext().getNativeEglContext();
    }

    public EglRenderer getEglRender() {
        return this.eglRenderer;
    }

    public int getPixelFormat() {
        int i10 = this.mPixelFormat;
        if (i10 != -1) {
            return i10;
        }
        throw new IllegalArgumentException("Pixel format is not set");
    }

    public void init(EglBase.Context context) {
        init(context, EglBase.CONFIG_PLAIN, new GlRectDrawer());
    }

    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.createEglSurface(surfaceTexture);
        this.mHasEglSurface = true;
        TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureAvailable(surfaceTexture, i10, i11);
        }
    }

    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.eglRenderer.releaseEglSurface(new Runnable() {
            public void run() {
                countDownLatch.countDown();
            }
        });
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureDestroyed(surfaceTexture);
        }
        return true;
    }

    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        String str = TAG;
        Log.e(str, "onSurfaceTextureSizeChanged: width- " + i10 + ", height: " + i11);
        TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
        }
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        TextureView.SurfaceTextureListener surfaceTextureListener = this.mSurfaceTextureListener;
        if (surfaceTextureListener != null) {
            surfaceTextureListener.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    public void release() {
        this.eglRenderer.release();
    }

    public void setBufferType(MediaIO.BufferType bufferType) {
        this.mBufferType = bufferType.intValue();
    }

    public void setPixelFormat(MediaIO.PixelFormat pixelFormat) {
        this.mPixelFormat = pixelFormat.intValue();
    }

    public void setRenderSurface(Surface surface) {
        ThreadUtils.checkIsOnMainThread();
        if (!this.mHasEglSurface) {
            this.mSurface = surface;
            this.eglRenderer.createEglSurface(surface);
            this.mHasEglSurface = true;
            return;
        }
        throw new IllegalStateException(ERROR_EGL);
    }

    public void setRenderView(SurfaceView surfaceView, SurfaceHolder.Callback callback) {
        ThreadUtils.checkIsOnMainThread();
        if (!this.mHasEglSurface) {
            this.mSurfaceView = surfaceView;
            this.mSurfaceViewListener = callback;
            surfaceView.getHolder().addCallback(this);
            return;
        }
        throw new IllegalStateException(ERROR_EGL);
    }

    public boolean start() {
        this.mStarted = true;
        return true;
    }

    public void stop() {
        this.mStarted = false;
    }

    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        ThreadUtils.checkIsOnMainThread();
        String str = TAG;
        Log.e(str, "surfaceChanged: format: " + i10 + " size: " + i11 + "x" + i12);
        SurfaceHolder.Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceChanged(surfaceHolder, i10, i11, i12);
        }
    }

    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        this.eglRenderer.createEglSurface(surfaceHolder.getSurface());
        this.mHasEglSurface = true;
        SurfaceHolder.Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceCreated(surfaceHolder);
        }
    }

    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        this.eglRenderer.releaseEglSurface(new Runnable() {
            public void run() {
                countDownLatch.countDown();
            }
        });
        ThreadUtils.awaitUninterruptibly(countDownLatch);
        SurfaceHolder.Callback callback = this.mSurfaceViewListener;
        if (callback != null) {
            callback.surfaceDestroyed(surfaceHolder);
        }
    }

    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        this.eglRenderer.init(context, iArr, glDrawer);
    }

    private void rendRGBAFrame(byte[] bArr, int i10, int i11, int i12, int i13, long j10) {
        if (bArr != null && bArr.length != 0) {
            final ByteBuffer wrap = ByteBuffer.wrap(bArr);
            VideoFrame videoFrame = new VideoFrame(new RgbaBuffer(wrap, i11, i12, new Runnable() {
                public void run() {
                    BaseVideoRenderer.this.releaseBuffer(wrap);
                }
            }), i13, j10);
            this.eglRenderer.renderFrame(videoFrame);
            videoFrame.release();
        }
    }

    public void consume(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, long j10) {
        if (this.mStarted) {
            if (i10 == 1) {
                rendI420Frame(byteBuffer, i10, i11, i12, i13, j10);
            } else if (i10 == 4) {
                rendRGBAFrame(byteBuffer, i10, i11, i12, i13, j10);
            }
        }
    }

    private void rendI420Frame(byte[] bArr, int i10, int i11, int i12, int i13, long j10) {
        JavaI420Buffer createYUV;
        if (bArr != null && bArr.length != 0 && (createYUV = JavaI420Buffer.createYUV(bArr, i11, i12)) != null) {
            VideoFrame videoFrame = new VideoFrame(createYUV, i13, j10);
            this.eglRenderer.renderFrame(videoFrame);
            videoFrame.release();
        }
    }

    public void setRenderSurface(SurfaceTexture surfaceTexture) {
        ThreadUtils.checkIsOnMainThread();
        if (!this.mHasEglSurface) {
            this.mSurfaceTexture = surfaceTexture;
            this.eglRenderer.createEglSurface(surfaceTexture);
            this.mHasEglSurface = true;
            return;
        }
        throw new IllegalStateException(ERROR_EGL);
    }

    public void setRenderView(TextureView textureView, TextureView.SurfaceTextureListener surfaceTextureListener) {
        ThreadUtils.checkIsOnMainThread();
        if (!this.mHasEglSurface) {
            this.mTextureView = textureView;
            this.mSurfaceTextureListener = surfaceTextureListener;
            textureView.setSurfaceTextureListener(this);
            return;
        }
        throw new IllegalStateException(ERROR_EGL);
    }

    public void consume(byte[] bArr, int i10, int i11, int i12, int i13, long j10) {
        if (this.mStarted) {
            if (i10 == 1) {
                rendI420Frame(bArr, i10, i11, i12, i13, j10);
            } else if (i10 == 4) {
                rendRGBAFrame(bArr, i10, i11, i12, i13, j10);
            }
        }
    }
}
