package io.agora.rtc.gl;

import android.graphics.Matrix;
import android.os.Handler;
import com.plaid.internal.f;
import io.agora.rtc.gl.EglBase;
import java.nio.ByteBuffer;

public class VideoFrame {
    private final Buffer buffer;
    private final int rotation;
    private final long timestampNs;

    public interface Buffer {
        Buffer cropAndScale(int i10, int i11, int i12, int i13, int i14, int i15);

        int getHeight();

        int getWidth();

        void release();

        void retain();

        I420Buffer toI420();
    }

    public interface I420Buffer extends Buffer {
        ByteBuffer getDataU();

        ByteBuffer getDataV();

        ByteBuffer getDataY();

        int getStrideU();

        int getStrideV();

        int getStrideY();
    }

    public interface TextureBuffer extends Buffer {
        public static final String TAG = "TEXBUF";

        public enum Type {
            OES(36197),
            RGB(3553);
            
            private final int glTarget;

            private Type(int i10) {
                this.glTarget = i10;
            }

            public int getGlTarget() {
                return this.glTarget;
            }
        }

        TextureBuffer flip(boolean z10);

        EglBase.Context getEglBaseContext();

        int getEglType();

        float[] getGlTransformMatrix();

        long getNativeBuffer();

        long getNativeEglContext();

        Object getRealEglContext();

        int getSequence();

        int getTextureId();

        int getTextureType();

        Handler getToI420Handler();

        Matrix getTransformMatrix();

        Type getType();

        YuvConverter getYuvConverter();

        String infoString();

        boolean isNativeBufferSupported();

        boolean isValidNativeBuffer();

        TextureBuffer rotate(int i10);

        TextureBuffer toAGraphicBufferEx();

        TextureBuffer toTextureBuffer();
    }

    public VideoFrame(Buffer buffer2, int i10, long j10) {
        if (buffer2 == null) {
            throw new IllegalArgumentException("buffer not allowed to be null");
        } else if (i10 % 90 == 0) {
            this.buffer = buffer2;
            this.rotation = i10;
            this.timestampNs = j10;
        } else {
            throw new IllegalArgumentException("rotation must be a multiple of 90");
        }
    }

    public static Buffer cropAndScaleI420(I420Buffer i420Buffer, int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i12 != i14) {
            I420Buffer i420Buffer2 = i420Buffer;
            int i16 = i13;
            int i17 = i15;
        } else if (i13 == i15) {
            ByteBuffer dataY = i420Buffer.getDataY();
            ByteBuffer dataU = i420Buffer.getDataU();
            ByteBuffer dataV = i420Buffer.getDataV();
            dataY.position(i10 + (i420Buffer.getStrideY() * i11));
            int i18 = i10 / 2;
            int i19 = i11 / 2;
            dataU.position((i420Buffer.getStrideU() * i19) + i18);
            dataV.position(i18 + (i19 * i420Buffer.getStrideV()));
            i420Buffer.retain();
            final I420Buffer i420Buffer3 = i420Buffer;
            return JavaI420Buffer.wrap(i420Buffer.getWidth(), i420Buffer.getHeight(), dataY.slice(), i420Buffer.getStrideY(), dataU.slice(), i420Buffer.getStrideU(), dataV.slice(), i420Buffer.getStrideV(), new Runnable() {
                public void run() {
                    i420Buffer3.release();
                }
            });
        } else {
            I420Buffer i420Buffer4 = i420Buffer;
        }
        JavaI420Buffer allocate = JavaI420Buffer.allocate(i14, i15);
        nativeCropAndScaleI420(i420Buffer.getDataY(), i420Buffer.getStrideY(), i420Buffer.getDataU(), i420Buffer.getStrideU(), i420Buffer.getDataV(), i420Buffer.getStrideV(), i10, i11, i12, i13, allocate.getDataY(), allocate.getStrideY(), allocate.getDataU(), allocate.getStrideU(), allocate.getDataV(), allocate.getStrideV(), i14, i15);
        return allocate;
    }

    public static final int getAgoraFormat(TextureBuffer textureBuffer) {
        return textureBuffer.getType() == TextureBuffer.Type.OES ? 11 : 10;
    }

    private static native void nativeCropAndScaleI420(ByteBuffer byteBuffer, int i10, ByteBuffer byteBuffer2, int i11, ByteBuffer byteBuffer3, int i12, int i13, int i14, int i15, int i16, ByteBuffer byteBuffer4, int i17, ByteBuffer byteBuffer5, int i18, ByteBuffer byteBuffer6, int i19, int i20, int i21);

    public Buffer getBuffer() {
        return this.buffer;
    }

    public int getRotatedHeight() {
        if (this.rotation % f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE == 0) {
            return this.buffer.getHeight();
        }
        return this.buffer.getWidth();
    }

    public int getRotatedWidth() {
        if (this.rotation % f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE == 0) {
            return this.buffer.getWidth();
        }
        return this.buffer.getHeight();
    }

    public int getRotation() {
        return this.rotation;
    }

    public long getTimestampNs() {
        return this.timestampNs;
    }

    public void release() {
        this.buffer.release();
    }

    public void retain() {
        this.buffer.retain();
    }
}
