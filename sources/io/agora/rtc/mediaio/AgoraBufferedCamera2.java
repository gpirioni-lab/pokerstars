package io.agora.rtc.mediaio;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.ImageFormat;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.media.Image;
import android.media.ImageReader;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.WindowManager;
import com.plaid.internal.f;
import io.agora.rtc.mediaio.MediaIO;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

@TargetApi(21)
public class AgoraBufferedCamera2 extends CameraSource {
    private static final int STATE_PREVIEW = 0;
    private static final int STATE_WAITING_LOCK = 1;
    private static final int STATE_WAITING_NON_PRECAPTURE = 3;
    private static final int STATE_WAITING_PRECAPTURE = 2;
    /* access modifiers changed from: private */
    public static final String TAG = "AgoraBufferedCamera2";
    private int cameraOrientation;
    private boolean isCameraFrontFacing;
    /* access modifiers changed from: private */
    public Handler mBackgroundHandler;
    private HandlerThread mBackgroundThread;
    /* access modifiers changed from: private */
    public byte[] mBufferArrayData;
    /* access modifiers changed from: private */
    public ByteBuffer mByteBufferData;
    /* access modifiers changed from: private */
    public CameraDevice mCameraDevice;
    private String mCameraId;
    /* access modifiers changed from: private */
    public Semaphore mCameraOpenCloseLock = new Semaphore(1);
    /* access modifiers changed from: private */
    public CameraCaptureSession.CaptureCallback mCaptureCallback = new CameraCaptureSession.CaptureCallback() {
        private void process(CaptureResult captureResult) {
            Integer num;
            Integer num2;
            int access$900 = AgoraBufferedCamera2.this.mState;
            if (access$900 == 1) {
                Integer num3 = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
                if (num3 != null) {
                    if ((4 == num3.intValue() || 5 == num3.intValue()) && (num = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE)) != null) {
                        num.intValue();
                    }
                }
            } else if (access$900 == 2) {
                Integer num4 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE);
                if (num4 == null || num4.intValue() == 5 || num4.intValue() == 4) {
                    int unused = AgoraBufferedCamera2.this.mState = 3;
                }
            } else if (access$900 == 3 && (num2 = (Integer) captureResult.get(CaptureResult.CONTROL_AE_STATE)) != null) {
                num2.intValue();
            }
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }
    };
    /* access modifiers changed from: private */
    public CameraCaptureSession mCaptureSession;
    private CameraCharacteristics mCharacteristics;
    private Context mContext;
    private boolean mFlashSupported;
    private ImageReader mImageReader;
    private final ImageReader.OnImageAvailableListener mOnImageAvailableListener = new ImageReader.OnImageAvailableListener() {
        /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x0139 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onImageAvailable(android.media.ImageReader r11) {
            /*
                r10 = this;
                java.lang.String r0 = "x"
                r1 = 0
                android.media.Image r1 = r11.acquireLatestImage()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r1 != 0) goto L_0x000f
                if (r1 == 0) goto L_0x000e
                r1.close()
            L_0x000e:
                return
            L_0x000f:
                int r2 = r1.getFormat()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3 = 35
                if (r2 != r3) goto L_0x010a
                android.media.Image$Plane[] r2 = r1.getPlanes()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r2 = r2.length     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3 = 3
                if (r2 == r3) goto L_0x0021
                goto L_0x010a
            L_0x0021:
                int r2 = r11.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r3 = r1.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r2 != r3) goto L_0x00cf
                int r2 = r11.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r3 = r1.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r2 != r3) goto L_0x00cf
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                byte[] r11 = r11.mBufferArrayData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2.readImageIntoBuffer(r1, r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r7 = r11.getFrameOrientation()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.IVideoFrameConsumer r0 = r11.consumer     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r0 == 0) goto L_0x0078
                io.agora.rtc.mediaio.CaptureParameters r11 = r11.mParameters     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r11 = r11.bufferType     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.MediaIO$BufferType r0 = io.agora.rtc.mediaio.MediaIO.BufferType.BYTE_ARRAY     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r0 = r0.intValue()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r11 != r0) goto L_0x0078
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.IVideoFrameConsumer r2 = r11.consumer     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                byte[] r3 = r11.mBufferArrayData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.CaptureParameters r11 = r11.mParameters     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r4 = r11.pixelFormat     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r5 = r1.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r6 = r1.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                long r8 = java.lang.System.currentTimeMillis()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r2.consumeByteArrayFrame(r3, r4, r5, r6, r7, r8)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                goto L_0x00cb
            L_0x0078:
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.IVideoFrameConsumer r0 = r11.consumer     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r0 == 0) goto L_0x00cb
                io.agora.rtc.mediaio.CaptureParameters r11 = r11.mParameters     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r11 = r11.bufferType     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.MediaIO$BufferType r0 = io.agora.rtc.mediaio.MediaIO.BufferType.BYTE_BUFFER     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r0 = r0.intValue()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                if (r11 != r0) goto L_0x00cb
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.nio.ByteBuffer r11 = r11.mByteBufferData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r11.rewind()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.nio.ByteBuffer r11 = r11.mByteBufferData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r0 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                byte[] r0 = r0.mBufferArrayData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r2 = 0
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r3 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                byte[] r3 = r3.mBufferArrayData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r3 = r3.length     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r11.put(r0, r2, r3)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.IVideoFrameConsumer r2 = r11.consumer     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.nio.ByteBuffer r3 = r11.mByteBufferData     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.AgoraBufferedCamera2 r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.this     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.mediaio.CaptureParameters r11 = r11.mParameters     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r4 = r11.pixelFormat     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r5 = r1.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r6 = r1.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                long r8 = java.lang.System.currentTimeMillis()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r2.consumeByteBufferFrame(r3, r4, r5, r6, r7, r8)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
            L_0x00cb:
                r1.close()
                return
            L_0x00cf:
                java.lang.IllegalStateException r2 = new java.lang.IllegalStateException     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.<init>()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r4 = "ImageReader size "
                r3.append(r4)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r4 = r11.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r4)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r0)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r11 = r11.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r11 = " did not match Image size: "
                r3.append(r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r11 = r1.getWidth()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r0)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r11 = r1.getHeight()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r3.append(r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r11 = r3.toString()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r2.<init>(r11)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                throw r2     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
            L_0x010a:
                java.lang.String r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r0.<init>()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r2 = "Unexpected image format: "
                r0.append(r2)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r2 = r1.getFormat()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r0.append(r2)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r2 = "or #planes:"
                r0.append(r2)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                android.media.Image$Plane[] r2 = r1.getPlanes()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                int r2 = r2.length     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r0.append(r2)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                java.lang.String r0 = r0.toString()     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                io.agora.rtc.internal.Logging.e(r11, r0)     // Catch:{ IllegalStateException -> 0x0148, Exception -> 0x0139 }
                r1.close()
                return
            L_0x0137:
                r11 = move-exception
                goto L_0x0158
            L_0x0139:
                java.lang.String r11 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG     // Catch:{ all -> 0x0137 }
                java.lang.String r0 = "fetch image failed..."
                android.util.Log.e(r11, r0)     // Catch:{ all -> 0x0137 }
                if (r1 == 0) goto L_0x0147
                r1.close()
            L_0x0147:
                return
            L_0x0148:
                r11 = move-exception
                java.lang.String r0 = io.agora.rtc.mediaio.AgoraBufferedCamera2.TAG     // Catch:{ all -> 0x0137 }
                java.lang.String r2 = "acquireLastest Image():"
                android.util.Log.e(r0, r2, r11)     // Catch:{ all -> 0x0137 }
                if (r1 == 0) goto L_0x0157
                r1.close()
            L_0x0157:
                return
            L_0x0158:
                if (r1 == 0) goto L_0x015d
                r1.close()
            L_0x015d:
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.mediaio.AgoraBufferedCamera2.AnonymousClass1.onImageAvailable(android.media.ImageReader):void");
        }
    };
    /* access modifiers changed from: private */
    public CaptureParameters mParameters;
    /* access modifiers changed from: private */
    public CaptureRequest mPreviewRequest;
    /* access modifiers changed from: private */
    public CaptureRequest.Builder mPreviewRequestBuilder;
    /* access modifiers changed from: private */
    public int mState = 0;
    private final CameraDevice.StateCallback mStateCallback = new CameraDevice.StateCallback() {
        public void onDisconnected(CameraDevice cameraDevice) {
            cameraDevice.close();
            CameraDevice unused = AgoraBufferedCamera2.this.mCameraDevice = null;
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }

        public void onError(CameraDevice cameraDevice, int i10) {
            cameraDevice.close();
            CameraDevice unused = AgoraBufferedCamera2.this.mCameraDevice = null;
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }

        public void onOpened(CameraDevice cameraDevice) {
            CameraDevice unused = AgoraBufferedCamera2.this.mCameraDevice = cameraDevice;
            AgoraBufferedCamera2.this.createCameraPreviewSession();
            AgoraBufferedCamera2.this.mCameraOpenCloseLock.release();
        }
    };

    static class CompareSizesByArea implements Comparator<Size> {
        CompareSizesByArea() {
        }

        public int compare(Size size, Size size2) {
            return Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        }
    }

    public AgoraBufferedCamera2(Context context) {
        this.mContext = context;
        CaptureParameters captureParameters = new CaptureParameters();
        this.mParameters = captureParameters;
        captureParameters.width = 640;
        captureParameters.height = 480;
        captureParameters.fps = 15;
        captureParameters.pixelFormat = MediaIO.PixelFormat.I420.intValue();
        this.mParameters.bufferType = MediaIO.BufferType.BYTE_BUFFER.intValue();
        this.mParameters.captureType = MediaIO.CaptureType.CAMERA.intValue();
        this.mParameters.contentHint = MediaIO.ContentHint.NONE.intValue();
    }

    private void allocateBuffer(int i10) {
        int i11;
        if (i10 == MediaIO.PixelFormat.I420.intValue()) {
            CaptureParameters captureParameters = this.mParameters;
            i11 = ((captureParameters.width * captureParameters.height) * ImageFormat.getBitsPerPixel(35)) / 8;
        } else {
            i11 = 0;
        }
        if (this.mParameters.bufferType == MediaIO.BufferType.BYTE_ARRAY.intValue()) {
            this.mBufferArrayData = new byte[i11];
        } else if (this.mParameters.bufferType == MediaIO.BufferType.BYTE_BUFFER.intValue()) {
            this.mBufferArrayData = new byte[i11];
            this.mByteBufferData = ByteBuffer.allocateDirect(i11);
        }
    }

    private static Size chooseOptimalSize(Size[] sizeArr, int i10, int i11, int i12, int i13, Size size) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int width = size.getWidth();
        int height = size.getHeight();
        for (Size size2 : sizeArr) {
            if (size2.getWidth() <= i12 && size2.getHeight() <= i13 && size2.getHeight() == (size2.getWidth() * height) / width) {
                if (size2.getWidth() < i10 || size2.getHeight() < i11) {
                    arrayList2.add(size2);
                } else {
                    arrayList.add(size2);
                }
            }
        }
        if (arrayList.size() > 0) {
            return (Size) Collections.min(arrayList, new CompareSizesByArea());
        }
        if (arrayList2.size() > 0) {
            return (Size) Collections.max(arrayList2, new CompareSizesByArea());
        }
        Log.e(TAG, "Couldn't find any suitable preview size");
        return sizeArr[0];
    }

    private void closeCamera() {
        try {
            this.mCameraOpenCloseLock.acquire();
            CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
            if (cameraCaptureSession != null) {
                cameraCaptureSession.close();
                this.mCaptureSession = null;
            }
            CameraDevice cameraDevice = this.mCameraDevice;
            if (cameraDevice != null) {
                cameraDevice.close();
                this.mCameraDevice = null;
            }
            ImageReader imageReader = this.mImageReader;
            if (imageReader != null) {
                imageReader.close();
                this.mImageReader = null;
            }
            this.mCameraOpenCloseLock.release();
        } catch (InterruptedException e10) {
            throw new RuntimeException("Interrupted while trying to lock camera closing.", e10);
        } catch (Throwable th2) {
            this.mCameraOpenCloseLock.release();
            throw th2;
        }
    }

    /* access modifiers changed from: private */
    public void createCameraPreviewSession() {
        try {
            CaptureRequest.Builder createCaptureRequest = this.mCameraDevice.createCaptureRequest(1);
            this.mPreviewRequestBuilder = createCaptureRequest;
            createCaptureRequest.set(CaptureRequest.CONTROL_AE_MODE, 1);
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_MODE, 1);
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
            if (this.mFlashSupported) {
                this.mPreviewRequestBuilder.set(CaptureRequest.CONTROL_AE_MODE, 2);
            }
            this.mPreviewRequestBuilder.addTarget(this.mImageReader.getSurface());
            this.mCameraDevice.createCaptureSession(Arrays.asList(new Surface[]{this.mImageReader.getSurface()}), new CameraCaptureSession.StateCallback() {
                public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
                    Log.e(AgoraBufferedCamera2.TAG, "Configure camera failed");
                }

                public void onConfigured(CameraCaptureSession cameraCaptureSession) {
                    if (AgoraBufferedCamera2.this.mCameraDevice != null) {
                        CameraCaptureSession unused = AgoraBufferedCamera2.this.mCaptureSession = cameraCaptureSession;
                        try {
                            AgoraBufferedCamera2 agoraBufferedCamera2 = AgoraBufferedCamera2.this;
                            CaptureRequest unused2 = agoraBufferedCamera2.mPreviewRequest = agoraBufferedCamera2.mPreviewRequestBuilder.build();
                            AgoraBufferedCamera2.this.mCaptureSession.setRepeatingRequest(AgoraBufferedCamera2.this.mPreviewRequest, AgoraBufferedCamera2.this.mCaptureCallback, AgoraBufferedCamera2.this.mBackgroundHandler);
                        } catch (CameraAccessException | IllegalStateException e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }, (Handler) null);
        } catch (CameraAccessException e10) {
            e10.printStackTrace();
        }
    }

    private void doStop() {
        closeCamera();
        stopBackgroundThread();
    }

    private int getAndroidImageFormat(int i10) {
        return i10 == MediaIO.PixelFormat.I420.intValue() ? 35 : 0;
    }

    private int getDeviceOrientation() {
        int rotation = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay().getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return f.SDK_ASSET_HEADER_NOT_LISTED_ERROR_VALUE;
        }
        if (rotation != 3) {
            return 0;
        }
        return 270;
    }

    /* access modifiers changed from: private */
    public int getFrameOrientation() {
        int deviceOrientation = getDeviceOrientation();
        if (!this.isCameraFrontFacing) {
            deviceOrientation = 360 - deviceOrientation;
        }
        return (this.cameraOrientation + deviceOrientation) % 360;
    }

    private void openCamera(int i10, int i11) {
        setUpCameraOutputs(i10, i11);
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
        try {
            if (this.mCameraOpenCloseLock.tryAcquire(2500, TimeUnit.MILLISECONDS)) {
                cameraManager.openCamera(this.mCameraId, this.mStateCallback, this.mBackgroundHandler);
                return;
            }
            throw new RuntimeException("Time out waiting to lock camera opening.");
        } catch (CameraAccessException e10) {
            Log.e(TAG, e10.toString());
        } catch (InterruptedException e11) {
            throw new RuntimeException("Interrupted while trying to lock camera opening.", e11);
        } catch (SecurityException e12) {
            Log.e(TAG, e12.toString());
        }
    }

    /* access modifiers changed from: private */
    public static void readImageIntoBuffer(Image image, byte[] bArr) {
        int i10;
        int i11;
        byte[] bArr2 = bArr;
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane[] planes = image.getPlanes();
        int i12 = 0;
        for (int i13 = 0; i13 < planes.length; i13++) {
            ByteBuffer buffer = planes[i13].getBuffer();
            int rowStride = planes[i13].getRowStride();
            int pixelStride = planes[i13].getPixelStride();
            if (i13 == 0) {
                i10 = width;
            } else {
                i10 = width / 2;
            }
            if (i13 == 0) {
                i11 = height;
            } else {
                i11 = height / 2;
            }
            if (pixelStride == 1 && rowStride == i10) {
                int i14 = i10 * i11;
                buffer.get(bArr2, i12, i14);
                i12 += i14;
            } else {
                byte[] bArr3 = new byte[rowStride];
                for (int i15 = 0; i15 < i11 - 1; i15++) {
                    buffer.get(bArr3, 0, rowStride);
                    int i16 = 0;
                    while (i16 < i10) {
                        bArr2[i12] = bArr3[i16 * pixelStride];
                        i16++;
                        i12++;
                    }
                }
                buffer.get(bArr3, 0, Math.min(rowStride, buffer.remaining()));
                int i17 = 0;
                while (i17 < i10) {
                    bArr2[i12] = bArr3[i17 * pixelStride];
                    i17++;
                    i12++;
                }
            }
        }
    }

    private void setUpCameraOutputs(int i10, int i11) {
        boolean z10;
        CameraManager cameraManager = (CameraManager) this.mContext.getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            int i12 = 0;
            while (true) {
                if (i12 >= cameraIdList.length) {
                    break;
                }
                String str = cameraIdList[i12];
                this.mCameraId = str;
                CameraCharacteristics cameraCharacteristics = cameraManager.getCameraCharacteristics(str);
                this.mCharacteristics = cameraCharacteristics;
                this.cameraOrientation = ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
                Boolean bool = (Boolean) this.mCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
                if (bool == null) {
                    z10 = false;
                } else {
                    z10 = bool.booleanValue();
                }
                this.mFlashSupported = z10;
                if (!this.isCameraFrontFacing) {
                    break;
                } else if (((Integer) this.mCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                    break;
                } else {
                    i12++;
                }
            }
            CaptureParameters captureParameters = this.mParameters;
            ImageReader newInstance = ImageReader.newInstance(captureParameters.width, captureParameters.height, getAndroidImageFormat(captureParameters.pixelFormat), 2);
            this.mImageReader = newInstance;
            newInstance.setOnImageAvailableListener(this.mOnImageAvailableListener, this.mBackgroundHandler);
        } catch (CameraAccessException e10) {
            e10.printStackTrace();
        } catch (NullPointerException unused) {
        }
    }

    private void startBackgroundThread() {
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.mBackgroundThread = handlerThread;
        handlerThread.start();
        this.mBackgroundHandler = new Handler(this.mBackgroundThread.getLooper());
    }

    private void stopBackgroundThread() {
        HandlerThread handlerThread = this.mBackgroundThread;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            try {
                this.mBackgroundThread.join();
                this.mBackgroundThread = null;
                this.mBackgroundHandler = null;
            } catch (InterruptedException e10) {
                e10.printStackTrace();
            }
        }
    }

    public int getBufferType() {
        return this.mParameters.bufferType;
    }

    public int getCaptureType() {
        return this.mParameters.captureType;
    }

    public int getContentHint() {
        return this.mParameters.contentHint;
    }

    public void onDispose() {
        doStop();
        this.mBufferArrayData = null;
        this.mByteBufferData = null;
    }

    public boolean onInitialize(IVideoFrameConsumer iVideoFrameConsumer) {
        this.consumer = iVideoFrameConsumer;
        allocateBuffer(this.mParameters.pixelFormat);
        return true;
    }

    public boolean onStart() {
        startBackgroundThread();
        CaptureParameters captureParameters = this.mParameters;
        openCamera(captureParameters.width, captureParameters.height);
        return true;
    }

    public void onStop() {
        doStop();
    }

    public void useFrontCamera(boolean z10) {
        this.isCameraFrontFacing = z10;
    }

    public AgoraBufferedCamera2(Context context, CaptureParameters captureParameters) {
        this.mContext = context;
        if (captureParameters != null) {
            CaptureParameters captureParameters2 = new CaptureParameters();
            this.mParameters = captureParameters2;
            captureParameters2.width = captureParameters.width;
            captureParameters2.height = captureParameters.height;
            captureParameters2.fps = captureParameters.fps;
            captureParameters2.pixelFormat = captureParameters.pixelFormat;
            captureParameters2.bufferType = captureParameters.bufferType;
            captureParameters2.captureType = captureParameters.captureType;
            captureParameters2.contentHint = captureParameters.contentHint;
        }
    }
}
