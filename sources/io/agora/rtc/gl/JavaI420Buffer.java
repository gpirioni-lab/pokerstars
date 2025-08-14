package io.agora.rtc.gl;

import io.agora.rtc.gl.VideoFrame;
import java.nio.ByteBuffer;

public class JavaI420Buffer implements VideoFrame.I420Buffer {
    private final ByteBuffer dataU;
    private final ByteBuffer dataV;
    private final ByteBuffer dataY;
    private final int height;
    private int refCount;
    private final Object refCountLock = new Object();
    private final Runnable releaseCallback;
    private final int strideU;
    private final int strideV;
    private final int strideY;
    private final int width;

    private JavaI420Buffer(int i10, int i11, ByteBuffer byteBuffer, int i12, ByteBuffer byteBuffer2, int i13, ByteBuffer byteBuffer3, int i14, Runnable runnable) {
        this.width = i10;
        this.height = i11;
        this.dataY = byteBuffer;
        this.dataU = byteBuffer2;
        this.dataV = byteBuffer3;
        this.strideY = i12;
        this.strideU = i13;
        this.strideV = i14;
        this.releaseCallback = runnable;
        this.refCount = 1;
    }

    public static JavaI420Buffer allocate(int i10, int i11) {
        int i12 = (i11 + 1) / 2;
        int i13 = (i10 + 1) / 2;
        int i14 = i10 * i11;
        int i15 = i14 + 0;
        int i16 = i13 * i12;
        int i17 = i15 + i16;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i14 + (i13 * 2 * i12));
        allocateDirect.position(0);
        allocateDirect.limit(i15);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(i15);
        allocateDirect.limit(i17);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i17);
        allocateDirect.limit(i17 + i16);
        return new JavaI420Buffer(i10, i11, slice, i10, slice2, i13, allocateDirect.slice(), i13, (Runnable) null);
    }

    public static JavaI420Buffer createYUV(byte[] bArr, int i10, int i11) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JavaI420Buffer allocate = allocate(i10, i11);
        ByteBuffer dataY2 = allocate.getDataY();
        ByteBuffer dataU2 = allocate.getDataU();
        ByteBuffer dataV2 = allocate.getDataV();
        int i12 = (i11 + 1) / 2;
        int strideY2 = i11 * allocate.getStrideY();
        int strideU2 = allocate.getStrideU() * i12;
        dataY2.put(bArr, 0, strideY2);
        dataU2.put(bArr, strideY2, strideU2);
        dataV2.put(bArr, strideY2 + strideU2, i12 * allocate.getStrideV());
        return allocate;
    }

    public static JavaI420Buffer wrap(int i10, int i11, ByteBuffer byteBuffer, int i12, ByteBuffer byteBuffer2, int i13, ByteBuffer byteBuffer3, int i14, Runnable runnable) {
        if (byteBuffer == null || byteBuffer2 == null || byteBuffer3 == null) {
            throw new IllegalArgumentException("Data buffers cannot be null.");
        } else if (!byteBuffer.isDirect() || !byteBuffer2.isDirect() || !byteBuffer3.isDirect()) {
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        } else {
            ByteBuffer slice = byteBuffer.slice();
            ByteBuffer slice2 = byteBuffer2.slice();
            ByteBuffer slice3 = byteBuffer3.slice();
            int i15 = (i11 + 1) / 2;
            int i16 = i12 * i11;
            int i17 = i13 * i15;
            int i18 = i15 * i14;
            if (slice.capacity() < i16) {
                throw new IllegalArgumentException("Y-buffer must be at least " + i16 + " bytes.");
            } else if (slice2.capacity() < i17) {
                throw new IllegalArgumentException("U-buffer must be at least " + i17 + " bytes.");
            } else if (slice3.capacity() >= i18) {
                return new JavaI420Buffer(i10, i11, slice, i12, slice2, i13, slice3, i14, runnable);
            } else {
                throw new IllegalArgumentException("V-buffer must be at least " + i18 + " bytes.");
            }
        }
    }

    public VideoFrame.Buffer cropAndScale(int i10, int i11, int i12, int i13, int i14, int i15) {
        return VideoFrame.cropAndScaleI420(this, i10, i11, i12, i13, i14, i15);
    }

    public ByteBuffer getDataU() {
        return this.dataU.slice();
    }

    public ByteBuffer getDataV() {
        return this.dataV.slice();
    }

    public ByteBuffer getDataY() {
        return this.dataY.slice();
    }

    public int getHeight() {
        return this.height;
    }

    public int getStrideU() {
        return this.strideU;
    }

    public int getStrideV() {
        return this.strideV;
    }

    public int getStrideY() {
        return this.strideY;
    }

    public int getWidth() {
        return this.width;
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
        retain();
        return this;
    }
}
