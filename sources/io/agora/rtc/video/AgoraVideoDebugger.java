package io.agora.rtc.video;

import android.app.Activity;
import android.view.ViewGroup;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.mediaio.AgoraSurfaceView;
import io.agora.rtc.mediaio.MediaIO;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class AgoraVideoDebugger {
    public static final boolean DIRECT_OES = false;
    public static final boolean ENABLE_DEBUG = false;
    public static final String TAG = "AgoraVideoDebugger";
    public static final boolean VERBOSE = false;
    public static final boolean VERBOSE_DETAIL = false;
    static DebugViewHolder capturePreviewHolder = null;
    static int droppedTextureFrameCnt = 0;
    static DebugViewHolder i420BufferPreviewHolder = null;
    static DebugViewHolder observerPreviewHolder = null;
    static DebugViewHolder textureBufferPreviewHolder = null;
    static int textureFrameCnt = 0;
    static boolean yuvRender = false;

    static class DebugViewHolder {
        AgoraSurfaceView agoraSurfaceView;
        boolean applyRotation;
        boolean followSourceDimension;
        boolean isInitialized = false;
        int lastSourceHeight = 0;
        int lastSourceWidth = 0;
        boolean mirror;

        public DebugViewHolder(AgoraSurfaceView agoraSurfaceView2, boolean z10, boolean z11, boolean z12) {
            this.agoraSurfaceView = agoraSurfaceView2;
            this.followSourceDimension = z10;
            this.mirror = z11;
            this.applyRotation = z12;
        }

        /* access modifiers changed from: package-private */
        public void init(EglBase.Context context, MediaIO.BufferType bufferType, MediaIO.PixelFormat pixelFormat) {
            if (!this.isInitialized) {
                this.agoraSurfaceView.init(context);
                this.agoraSurfaceView.setBufferType(bufferType);
                this.agoraSurfaceView.setPixelFormat(pixelFormat);
                this.agoraSurfaceView.setMirror(this.mirror);
                this.agoraSurfaceView.onInitialize();
                this.agoraSurfaceView.onStart();
                this.isInitialized = true;
            }
        }

        /* access modifiers changed from: package-private */
        public void reset() {
            AgoraSurfaceView agoraSurfaceView2 = this.agoraSurfaceView;
            if (agoraSurfaceView2 != null) {
                if (this.isInitialized) {
                    agoraSurfaceView2.onStop();
                    this.agoraSurfaceView.onDispose();
                }
                this.agoraSurfaceView = null;
            }
            this.followSourceDimension = false;
            this.mirror = false;
            this.applyRotation = false;
            this.lastSourceWidth = 0;
            this.lastSourceHeight = 0;
            this.isInitialized = false;
        }

        /* access modifiers changed from: package-private */
        public void setupViewUI(final int i10, final int i11, final int i12) {
            if (!this.followSourceDimension) {
                return;
            }
            if (this.lastSourceWidth != i11 || this.lastSourceHeight != i12) {
                this.agoraSurfaceView.post(new Runnable() {
                    public void run() {
                        boolean z10;
                        int i10;
                        int i11;
                        int i12;
                        DebugViewHolder debugViewHolder = DebugViewHolder.this;
                        if (!debugViewHolder.applyRotation || !((i12 = i10) == 90 || i12 == 270)) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        ViewGroup.LayoutParams layoutParams = debugViewHolder.agoraSurfaceView.getLayoutParams();
                        if (z10) {
                            i10 = i12;
                        } else {
                            i10 = i11;
                        }
                        layoutParams.width = i10;
                        ViewGroup.LayoutParams layoutParams2 = DebugViewHolder.this.agoraSurfaceView.getLayoutParams();
                        if (z10) {
                            i11 = i11;
                        } else {
                            i11 = i12;
                        }
                        layoutParams2.height = i11;
                    }
                });
                this.lastSourceWidth = i11;
                this.lastSourceHeight = i12;
            }
        }
    }

    public static ByteBuffer convertI420ToCompactByteBuffer(VideoFrame.I420Buffer i420Buffer) {
        int width = i420Buffer.getWidth();
        int height = i420Buffer.getHeight();
        int i10 = (height + 1) / 2;
        int i11 = (width + 1) / 2;
        int i12 = width * height;
        int i13 = i12 + 0;
        int i14 = i11 * i10;
        int i15 = i13 + i14;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i12 + (i11 * 2 * i10));
        allocateDirect.position(0);
        allocateDirect.limit(i13);
        ByteBuffer slice = allocateDirect.slice();
        allocateDirect.position(i13);
        allocateDirect.limit(i15);
        ByteBuffer slice2 = allocateDirect.slice();
        allocateDirect.position(i15);
        allocateDirect.limit(i15 + i14);
        ByteBuffer slice3 = allocateDirect.slice();
        ByteBuffer dataY = i420Buffer.getDataY();
        for (int i16 = 0; i16 < height; i16++) {
            int strideY = i420Buffer.getStrideY() * i16;
            dataY.limit(strideY + width);
            dataY.position(strideY);
            slice.put(dataY.slice());
        }
        ByteBuffer dataU = i420Buffer.getDataU();
        for (int i17 = 0; i17 < i10; i17++) {
            int strideU = i420Buffer.getStrideU() * i17;
            dataU.limit(strideU + i11);
            dataU.position(strideU);
            slice2.put(dataU.slice());
        }
        ByteBuffer dataV = i420Buffer.getDataV();
        for (int i18 = 0; i18 < i10; i18++) {
            int strideV = i420Buffer.getStrideV() * i18;
            dataV.limit(strideV + i11);
            dataV.position(strideV);
            slice3.put(dataV.slice());
        }
        allocateDirect.position(0);
        return allocateDirect;
    }

    public static AgoraSurfaceView exampleUsage(Activity activity) {
        AgoraSurfaceView agoraSurfaceView = new AgoraSurfaceView(activity);
        ((ViewGroup) activity.findViewById(16908290)).addView(agoraSurfaceView, 360, 640);
        agoraSurfaceView.setZOrderOnTop(true);
        setCapturePreview(agoraSurfaceView, false, true, true, false);
        return agoraSurfaceView;
    }

    public static int getAgoraVideoFrameFormat(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES ? 11 : 10;
    }

    public static MediaIO.PixelFormat getMediaIOPixelFormat(VideoFrame.TextureBuffer textureBuffer) {
        return textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES ? MediaIO.PixelFormat.TEXTURE_OES : MediaIO.PixelFormat.TEXTURE_2D;
    }

    public static void onCaptureVideoFrame(byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10) {
    }

    static void onDropTextureBuffer(long j10) {
    }

    public static void onI420Buffer(VideoFrame.I420Buffer i420Buffer, int i10, long j10) {
    }

    static void onRawBufferAvailable(VideoCapture videoCapture, byte[] bArr, int i10) {
    }

    static void onTextureAndRawBufferAvailable(VideoCapture videoCapture, VideoFrame.TextureBuffer textureBuffer, int i10, long j10, byte[] bArr, int i11) {
    }

    public static void onTextureBuffer(VideoFrame.TextureBuffer textureBuffer, int i10, long j10) {
    }

    static void onTextureBufferAvailable(VideoCapture videoCapture, EglBase.Context context, VideoFrame.TextureBuffer textureBuffer, int i10, long j10) {
    }

    static void reset() {
    }

    public static void setCapturePreview(AgoraSurfaceView agoraSurfaceView) {
        setCapturePreview(agoraSurfaceView, true, true, true, false);
    }

    public static void setCapturePreview(AgoraSurfaceView agoraSurfaceView, boolean z10, boolean z11, boolean z12, boolean z13) {
    }

    public static void setI420BufferPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static void setObserverPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static void setTextureBufferPreview(AgoraSurfaceView agoraSurfaceView) {
    }

    public static void textureDump(VideoFrame.TextureBuffer textureBuffer, FileOutputStream fileOutputStream) {
        VideoFrame.I420Buffer i420;
        if (textureBuffer != null && fileOutputStream != null && (i420 = textureBuffer.toI420()) != null) {
            try {
                ByteBuffer convertI420ToCompactByteBuffer = convertI420ToCompactByteBuffer(i420);
                FileChannel channel = fileOutputStream.getChannel();
                channel.write(convertI420ToCompactByteBuffer);
                channel.close();
            } catch (IOException e10) {
                e10.printStackTrace();
            }
        }
    }
}
