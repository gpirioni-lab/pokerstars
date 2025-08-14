package io.agora.rtc.gl;

import io.agora.rtc.gl.VideoFrame;
import java.nio.ByteBuffer;

public class RgbaBuffer implements VideoFrame.Buffer {
    private final ByteBuffer mBuffer;
    private int mHeight;
    private int mWidth;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;

    public RgbaBuffer(ByteBuffer byteBuffer, int i10, int i11, Runnable runnable) {
        this.mBuffer = byteBuffer;
        this.mWidth = i10;
        this.mHeight = i11;
        this.releaseCallback = runnable;
    }

    public VideoFrame.Buffer cropAndScale(int i10, int i11, int i12, int i13, int i14, int i15) {
        return null;
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getWidth() {
        return this.mWidth;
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

    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    public VideoFrame.I420Buffer toI420() {
        return null;
    }
}
