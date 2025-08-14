package io.agora.rtc.mediaio;

import java.nio.ByteBuffer;

public class AgoraDefaultRender implements IVideoSink {
    public void consumeByteArrayFrame(byte[] bArr, int i10, int i11, int i12, int i13, long j10) {
    }

    public void consumeByteBufferFrame(ByteBuffer byteBuffer, int i10, int i11, int i12, int i13, long j10) {
    }

    public void consumeTextureFrame(int i10, int i11, int i12, int i13, int i14, long j10, float[] fArr) {
    }

    public int getBufferType() {
        return 0;
    }

    public long getEGLContextHandle() {
        return 0;
    }

    public int getPixelFormat() {
        return 0;
    }

    public void onDispose() {
    }

    public boolean onInitialize() {
        return true;
    }

    public boolean onStart() {
        return true;
    }

    public void onStop() {
    }
}
