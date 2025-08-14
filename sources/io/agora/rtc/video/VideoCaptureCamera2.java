package io.agora.rtc.video;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.Face;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import com.google.android.exoplayer2.C;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.SurfaceTextureHelper;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.video.VideoCapture;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

@TargetApi(21)
public class VideoCaptureCamera2 extends VideoCapture implements SurfaceTextureHelper.OnTextureFrameAvailableListener {
    private static final int DEFAULT_MATCH_FPS = 15;
    private static final float DEFAULT_VALUE = -1.0f;
    private static final String TAG = "CAMERA2";
    private static final boolean VERBOSE = false;
    /* access modifiers changed from: private */
    public static final MeteringRectangle[] ZERO_WEIGHT_3A_REGION = {new MeteringRectangle(0, 0, 0, 0, 0)};
    private static final float ZOOM_UNSUPPORTED_DEFAULT_VALUE = 1.0f;
    private static final double kNanoSecondsToFps = 1.0E-9d;
    private static boolean usingLibyuv = false;
    /* access modifiers changed from: private */
    public int[] distanceArray = null;
    /* access modifiers changed from: private */
    public boolean faceDistaneEnabled = false;
    /* access modifiers changed from: private */
    public MeteringRectangle[] mAFAERegions = ZERO_WEIGHT_3A_REGION;
    private CameraCaptureSession.CaptureCallback mAfCaptureCallback = new CameraCaptureSession.CaptureCallback() {
        private void process(CaptureResult captureResult) {
            Integer num = (Integer) captureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num != null && VideoCaptureCamera2.this.mPreviewBuilder != null) {
                if (4 == num.intValue() || 5 == num.intValue()) {
                    VideoCaptureCamera2.this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
                    VideoCaptureCamera2.this.startNormalPreview();
                }
            }
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            process(totalCaptureResult);
        }

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
            process(captureResult);
        }
    };
    private int mAntiBandingMode = 3;
    public CameraManager.AvailabilityCallback mAvailabilityCallback = new CameraManager.AvailabilityCallback() {
        public synchronized void onCameraAvailable(String str) {
            super.onCameraAvailable(str);
            if (VideoCaptureCamera2.this.mCameraState == CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.tryOpenCamera() == 0) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                    if (j10 != 0) {
                        videoCaptureCamera2.onCameraError(j10, "no error");
                    }
                } else {
                    Logging.e(VideoCaptureCamera2.TAG, "start capture failed");
                }
            }
        }

        public synchronized void onCameraUnavailable(String str) {
            super.onCameraUnavailable(str);
            Logging.e(VideoCaptureCamera2.TAG, "Camera " + str + " unavailable");
        }
    };
    /* access modifiers changed from: private */
    public CameraDevice mCameraDevice = null;
    /* access modifiers changed from: private */
    public CameraState mCameraState = CameraState.STOPPED;
    /* access modifiers changed from: private */
    public final Object mCameraStateLock = new Object();
    private HandlerThread mCameraStateThread = null;
    /* access modifiers changed from: private */
    public final CameraCaptureSession.CaptureCallback mCaptureCallback = new CameraCaptureSession.CaptureCallback() {
        private long mLastFocusedTs;

        private void notifyCameraFocusAreaChanged(Rect rect, Rect rect2) {
            Rect sensorToNormalizedPreview = CoordinatesTransform.sensorToNormalizedPreview(rect2, VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect);
            Logging.d(VideoCaptureCamera2.TAG, "face bound = " + rect2.toString());
            Logging.d(VideoCaptureCamera2.TAG, "rect (-1000, 1000) = " + sensorToNormalizedPreview.toString());
            boolean z10 = true;
            if (VideoCaptureCamera2.this.mId != 1) {
                z10 = false;
            }
            RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(sensorToNormalizedPreview, 0, z10);
            Logging.d(VideoCaptureCamera2.TAG, "preview size width = " + VideoCaptureCamera2.this.mCaptureWidth + " height = " + VideoCaptureCamera2.this.mCaptureHeight);
            Logging.d(VideoCaptureCamera2.TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom + "isMirror =" + z10);
            float f10 = normalizedFaceRect.left;
            float f11 = normalizedFaceRect.top;
            float width = normalizedFaceRect.width();
            float height = normalizedFaceRect.height();
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
            if (j10 != 0) {
                videoCaptureCamera2.NotifyCameraFocusAreaChanged(f10, f11, width, height, j10);
            }
        }

        private void notifyFaceDetection(Rect rect, Face[] faceArr) {
            RectF[] unused = VideoCaptureCamera2.this.rectArray = null;
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            boolean z10 = true;
            if (videoCaptureCamera2.mId != 1) {
                z10 = false;
            }
            if (faceArr != null && faceArr.length > 0) {
                int length = faceArr.length;
                RectF[] unused2 = videoCaptureCamera2.rectArray = new RectF[length];
                int[] unused3 = VideoCaptureCamera2.this.distanceArray = new int[length];
                for (int i10 = 0; i10 < length; i10++) {
                    VideoCaptureCamera2.this.rectArray[i10] = CoordinatesTransform.normalizedFaceRect(CoordinatesTransform.sensorToNormalizedPreview(faceArr[i10].getBounds(), VideoCaptureCamera2.this.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, rect), 0, z10);
                    VideoCaptureCamera2.this.distanceArray[i10] = 5;
                }
                Logging.d(VideoCaptureCamera2.TAG, "before notify face");
                VideoCaptureCamera2 videoCaptureCamera22 = VideoCaptureCamera2.this;
                videoCaptureCamera22.NotifyFaceDetection(videoCaptureCamera22.mCaptureWidth, VideoCaptureCamera2.this.mCaptureHeight, VideoCaptureCamera2.this.rectArray, (long) length, VideoCaptureCamera2.this.mNativeVideoCaptureDeviceAndroid);
            }
        }

        private void process(CaptureResult captureResult) {
            Face[] faceArr = (Face[]) captureResult.get(CaptureResult.STATISTICS_FACES);
            if (faceArr == null || faceArr.length <= 0) {
                MeteringRectangle[] unused = VideoCaptureCamera2.this.mAFAERegions = VideoCaptureCamera2.ZERO_WEIGHT_3A_REGION;
            } else if (System.currentTimeMillis() - this.mLastFocusedTs < C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                if (faceArr[0].getScore() > 20) {
                    notifyCameraFocusAreaChanged((Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION), faceArr[0].getBounds());
                }
            } else if (faceArr[0].getScore() > 50) {
                MeteringRectangle[] unused2 = VideoCaptureCamera2.this.mAFAERegions = new MeteringRectangle[]{new MeteringRectangle(faceArr[0].getBounds(), 1000)};
                if (VideoCaptureCamera2.this.mPreviewBuilder != null) {
                    VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                    videoCaptureCamera2.addRegionsToCaptureRequestBuilder(videoCaptureCamera2.mPreviewBuilder);
                    if (VideoCaptureCamera2.this.mCameraState == CameraState.STARTED) {
                        try {
                            Rect rect = (Rect) captureResult.get(CaptureResult.SCALER_CROP_REGION);
                            Logging.d(VideoCaptureCamera2.TAG, "cropRegion = " + rect.toString());
                            Logging.d(VideoCaptureCamera2.TAG, "capture size wxh = " + VideoCaptureCamera2.this.mCaptureWidth + " x " + VideoCaptureCamera2.this.mCaptureHeight);
                            notifyCameraFocusAreaChanged(rect, faceArr[0].getBounds());
                            if (VideoCaptureCamera2.this.mCaptureSession != null) {
                                synchronized (VideoCaptureCamera2.this.mCaptureSessionLock) {
                                    if (VideoCaptureCamera2.this.mCaptureSession != null) {
                                        VideoCaptureCamera2.this.mCaptureSession.capture(VideoCaptureCamera2.this.mPreviewBuilder.build(), VideoCaptureCamera2.this.mCaptureCallback, (Handler) null);
                                    }
                                }
                            }
                            int unused3 = VideoCaptureCamera2.this.createCaptureRequest();
                            this.mLastFocusedTs = System.currentTimeMillis();
                        } catch (Exception e10) {
                            Logging.e(VideoCaptureCamera2.TAG, "capture: " + e10);
                        }
                    }
                }
            }
        }

        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            if (VideoCaptureCamera2.this.mIsAutoFaceFocusEnabled && VideoCaptureCamera2.this.isAutoFaceFocusSupported()) {
                process(totalCaptureResult);
            }
            if (VideoCaptureCamera2.this.faceDistaneEnabled) {
                notifyFaceDetection((Rect) totalCaptureResult.get(CaptureResult.SCALER_CROP_REGION), (Face[]) totalCaptureResult.get(CaptureResult.STATISTICS_FACES));
            }
        }

        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) {
        }
    };
    /* access modifiers changed from: private */
    public byte[] mCaptureData;
    private int mCaptureFormat = 35;
    private int mCaptureFps = -1;
    /* access modifiers changed from: private */
    public int mCaptureHeight = -1;
    /* access modifiers changed from: private */
    public CameraCaptureSession mCaptureSession = null;
    /* access modifiers changed from: private */
    public final Object mCaptureSessionLock = new Object();
    /* access modifiers changed from: private */
    public int mCaptureWidth = -1;
    private float mCurZoomRatio = 1.0f;
    private int mEdgeEnhanceMode = 0;
    private int mFaceDetectMode;
    private boolean mFaceDetectSupported;
    /* access modifiers changed from: private */
    public ImageReader mImageReader = null;
    /* access modifiers changed from: private */
    public final Object mImageReaderLock = new Object();
    /* access modifiers changed from: private */
    public boolean mIsAutoFaceFocusEnabled = false;
    private final boolean mIsCameraFacingFront;
    private float mLastZoomRatio = -1.0f;
    private CameraManager mManager = null;
    private float mMaxZoom = -1.0f;
    private int mNoiseReductionMode = 1;
    /* access modifiers changed from: private */
    public CaptureRequest.Builder mPreviewBuilder = null;
    private HandlerThread mPreviewThread = null;
    private Rect mSensorRect = null;
    private Handler mStateHandler = null;
    private Surface mTextureOutputSurface;
    private int mVideoStabilityMode = 0;
    /* access modifiers changed from: private */
    public RectF[] rectArray = null;

    private enum CameraState {
        OPENING,
        STARTED,
        EVICTED,
        STOPPED
    }

    private class CaptureSessionListener extends CameraCaptureSession.StateCallback {
        private CaptureSessionListener() {
        }

        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
            Logging.e(VideoCaptureCamera2.TAG, "onConfigureFailed");
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
            }
            VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
            long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
            if (j10 != 0) {
                videoCaptureCamera2.onCameraError(j10, "Camera session configuration error");
            }
        }

        public void onConfigured(CameraCaptureSession cameraCaptureSession) {
            CameraCaptureSession unused = VideoCaptureCamera2.this.mCaptureSession = cameraCaptureSession;
            if (VideoCaptureCamera2.this.createCaptureRequest() != 0) {
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j10 != 0) {
                    videoCaptureCamera2.onCameraError(j10, "Fail to setup capture session");
                    return;
                }
                return;
            }
            VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STARTED);
        }
    }

    private class CrStateListener extends CameraDevice.StateCallback {
        private CrStateListener() {
        }

        public void onDisconnected(CameraDevice cameraDevice) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.STOPPED) {
                Logging.w(VideoCaptureCamera2.TAG, "camera client is evicted by other application");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j10 != 0) {
                    videoCaptureCamera2.onCameraError(j10, "Camera device evicted by other application");
                }
                Logging.i(VideoCaptureCamera2.TAG, "Camera device enter state: EVICTED");
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    CameraDevice unused = VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.EVICTED);
            }
        }

        public void onError(CameraDevice cameraDevice, int i10) {
            if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                if (VideoCaptureCamera2.this.mCameraDevice != null) {
                    VideoCaptureCamera2.this.mCameraDevice.close();
                    CameraDevice unused = VideoCaptureCamera2.this.mCameraDevice = null;
                }
                VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                Logging.e(VideoCaptureCamera2.TAG, "CameraDevice Error :" + Integer.toString(i10));
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j10 != 0) {
                    videoCaptureCamera2.onCameraError(j10, "Camera device error" + Integer.toString(i10));
                }
            }
        }

        public void onOpened(CameraDevice cameraDevice) {
            CameraDevice unused = VideoCaptureCamera2.this.mCameraDevice = cameraDevice;
            if (VideoCaptureCamera2.this.doStartCapture() < 0) {
                int unused2 = VideoCaptureCamera2.this.doStopCapture();
                if (VideoCaptureCamera2.this.mCameraState != CameraState.EVICTED) {
                    VideoCaptureCamera2.this.changeCameraStateAndNotify(CameraState.STOPPED);
                }
                Logging.e(VideoCaptureCamera2.TAG, "Camera startCapture failed!!");
                VideoCaptureCamera2 videoCaptureCamera2 = VideoCaptureCamera2.this;
                long j10 = videoCaptureCamera2.mNativeVideoCaptureDeviceAndroid;
                if (j10 != 0) {
                    videoCaptureCamera2.onCameraError(j10, "Error configuring camera");
                }
            }
        }
    }

    private class ImageReaderListener implements ImageReader.OnImageAvailableListener {
        private ImageReaderListener() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0047, code lost:
            if (r1 == null) goto L_0x004c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
            r1.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:0x004d, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:52:0x0108, code lost:
            if (r1 == null) goto L_0x010d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
            r1.close();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:56:0x010e, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:66:0x0115, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onImageAvailable(android.media.ImageReader r9) {
            /*
                r8 = this;
                io.agora.rtc.video.VideoCaptureCamera2 r0 = io.agora.rtc.video.VideoCaptureCamera2.this
                java.lang.Object r0 = r0.mCameraStateLock
                monitor-enter(r0)
                r1 = 0
                io.agora.rtc.video.VideoCaptureCamera2 r2 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ IllegalStateException -> 0x0118 }
                io.agora.rtc.video.VideoCaptureCamera2$CameraState r2 = r2.mCameraState     // Catch:{ IllegalStateException -> 0x0118 }
                io.agora.rtc.video.VideoCaptureCamera2$CameraState r3 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STARTED     // Catch:{ IllegalStateException -> 0x0118 }
                if (r2 != r3) goto L_0x0114
                if (r9 != 0) goto L_0x0016
                goto L_0x0114
            L_0x0016:
                io.agora.rtc.video.VideoCaptureCamera2 r2 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ IllegalStateException -> 0x0118 }
                byte[] r2 = r2.mCaptureData     // Catch:{ IllegalStateException -> 0x0118 }
                if (r2 == 0) goto L_0x0112
                io.agora.rtc.video.VideoCaptureCamera2 r2 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ IllegalStateException -> 0x0118 }
                byte[] r2 = r2.mCaptureData     // Catch:{ IllegalStateException -> 0x0118 }
                int r2 = r2.length     // Catch:{ IllegalStateException -> 0x0118 }
                if (r2 == 0) goto L_0x0112
                io.agora.rtc.video.VideoCaptureCamera2 r2 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ IllegalStateException -> 0x0118 }
                android.media.ImageReader r2 = r2.mImageReader     // Catch:{ IllegalStateException -> 0x0118 }
                if (r2 != 0) goto L_0x0031
                goto L_0x0112
            L_0x0031:
                io.agora.rtc.video.VideoCaptureCamera2 r2 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ IllegalStateException -> 0x0118 }
                java.lang.Object r2 = r2.mImageReaderLock     // Catch:{ IllegalStateException -> 0x0118 }
                monitor-enter(r2)     // Catch:{ IllegalStateException -> 0x0118 }
                io.agora.rtc.video.VideoCaptureCamera2 r3 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ all -> 0x010f }
                android.media.ImageReader r3 = r3.mImageReader     // Catch:{ all -> 0x010f }
                if (r3 == 0) goto L_0x0107
                android.media.Image r1 = r9.acquireLatestImage()     // Catch:{ all -> 0x010f }
                if (r1 != 0) goto L_0x004e
                monitor-exit(r2)     // Catch:{ all -> 0x010f }
                if (r1 == 0) goto L_0x004c
                r1.close()     // Catch:{ all -> 0x012d }
            L_0x004c:
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x004e:
                int r3 = r1.getFormat()     // Catch:{ all -> 0x010f }
                r4 = 35
                if (r3 != r4) goto L_0x00da
                android.media.Image$Plane[] r3 = r1.getPlanes()     // Catch:{ all -> 0x010f }
                int r3 = r3.length     // Catch:{ all -> 0x010f }
                r4 = 3
                if (r3 == r4) goto L_0x0060
                goto L_0x00da
            L_0x0060:
                int r3 = r9.getWidth()     // Catch:{ all -> 0x010f }
                int r4 = r1.getWidth()     // Catch:{ all -> 0x010f }
                if (r3 != r4) goto L_0x009b
                int r3 = r9.getHeight()     // Catch:{ all -> 0x010f }
                int r4 = r1.getHeight()     // Catch:{ all -> 0x010f }
                if (r3 != r4) goto L_0x009b
                io.agora.rtc.video.VideoCaptureCamera2 r9 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ all -> 0x010f }
                byte[] r9 = r9.mCaptureData     // Catch:{ all -> 0x010f }
                io.agora.rtc.video.VideoCaptureCamera2.readImageIntoBuffer(r1, r9)     // Catch:{ all -> 0x010f }
                io.agora.rtc.video.VideoCaptureCamera2 r9 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ all -> 0x010f }
                long r3 = r9.mNativeVideoCaptureDeviceAndroid     // Catch:{ all -> 0x010f }
                r5 = 0
                int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                if (r7 == 0) goto L_0x0093
                byte[] r3 = r9.mCaptureData     // Catch:{ all -> 0x010f }
                io.agora.rtc.video.VideoCaptureCamera2 r4 = io.agora.rtc.video.VideoCaptureCamera2.this     // Catch:{ all -> 0x010f }
                int r4 = r4.mExpectedRawBufferSize     // Catch:{ all -> 0x010f }
                r9.onRawBufferAvailable(r3, r4)     // Catch:{ all -> 0x010f }
                goto L_0x0107
            L_0x0093:
                java.lang.String r9 = "CAMERA2"
                java.lang.String r3 = "warning mNativeVideoCaptureDeviceAndroid = 0, error"
                io.agora.rtc.internal.Logging.w(r9, r3)     // Catch:{ all -> 0x010f }
                goto L_0x0107
            L_0x009b:
                java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ all -> 0x010f }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x010f }
                r4.<init>()     // Catch:{ all -> 0x010f }
                java.lang.String r5 = "ImageReader size "
                r4.append(r5)     // Catch:{ all -> 0x010f }
                int r5 = r9.getWidth()     // Catch:{ all -> 0x010f }
                r4.append(r5)     // Catch:{ all -> 0x010f }
                java.lang.String r5 = "x"
                r4.append(r5)     // Catch:{ all -> 0x010f }
                int r9 = r9.getHeight()     // Catch:{ all -> 0x010f }
                r4.append(r9)     // Catch:{ all -> 0x010f }
                java.lang.String r9 = " did not match Image size: "
                r4.append(r9)     // Catch:{ all -> 0x010f }
                int r9 = r1.getWidth()     // Catch:{ all -> 0x010f }
                r4.append(r9)     // Catch:{ all -> 0x010f }
                java.lang.String r9 = "x"
                r4.append(r9)     // Catch:{ all -> 0x010f }
                int r9 = r1.getHeight()     // Catch:{ all -> 0x010f }
                r4.append(r9)     // Catch:{ all -> 0x010f }
                java.lang.String r9 = r4.toString()     // Catch:{ all -> 0x010f }
                r3.<init>(r9)     // Catch:{ all -> 0x010f }
                throw r3     // Catch:{ all -> 0x010f }
            L_0x00da:
                java.lang.String r9 = "CAMERA2"
                java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x010f }
                r3.<init>()     // Catch:{ all -> 0x010f }
                java.lang.String r4 = "Unexpected image format: "
                r3.append(r4)     // Catch:{ all -> 0x010f }
                int r4 = r1.getFormat()     // Catch:{ all -> 0x010f }
                r3.append(r4)     // Catch:{ all -> 0x010f }
                java.lang.String r4 = "or #planes:"
                r3.append(r4)     // Catch:{ all -> 0x010f }
                android.media.Image$Plane[] r4 = r1.getPlanes()     // Catch:{ all -> 0x010f }
                int r4 = r4.length     // Catch:{ all -> 0x010f }
                r3.append(r4)     // Catch:{ all -> 0x010f }
                java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x010f }
                io.agora.rtc.internal.Logging.e(r9, r3)     // Catch:{ all -> 0x010f }
                monitor-exit(r2)     // Catch:{ all -> 0x010f }
                r1.close()     // Catch:{ all -> 0x012d }
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x0107:
                monitor-exit(r2)     // Catch:{ all -> 0x010f }
                if (r1 == 0) goto L_0x010d
                r1.close()     // Catch:{ all -> 0x012d }
            L_0x010d:
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x010f:
                r9 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x010f }
                throw r9     // Catch:{ IllegalStateException -> 0x0118 }
            L_0x0112:
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x0114:
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x0116:
                r9 = move-exception
                goto L_0x0127
            L_0x0118:
                r9 = move-exception
                java.lang.String r2 = "CAMERA2"
                java.lang.String r3 = "acquireLastest Image():"
                io.agora.rtc.internal.Logging.e(r2, r3, r9)     // Catch:{ all -> 0x0116 }
                if (r1 == 0) goto L_0x0125
                r1.close()     // Catch:{ all -> 0x012d }
            L_0x0125:
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                return
            L_0x0127:
                if (r1 == 0) goto L_0x012c
                r1.close()     // Catch:{ all -> 0x012d }
            L_0x012c:
                throw r9     // Catch:{ all -> 0x012d }
            L_0x012d:
                r9 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x012d }
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.ImageReaderListener.onImageAvailable(android.media.ImageReader):void");
        }
    }

    VideoCaptureCamera2(Context context, int i10, int i11, EglBase.Context context2, long j10) {
        super(context, i10, i11, context2, j10);
        this.mIsCameraFacingFront = isCameraFacingFront(context, i10);
    }

    /* access modifiers changed from: private */
    public void addRegionsToCaptureRequestBuilder(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
        builder.set(CaptureRequest.CONTROL_AE_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_REGIONS, this.mAFAERegions);
        builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    }

    /* access modifiers changed from: private */
    public void changeCameraStateAndNotify(CameraState cameraState) {
        synchronized (this.mCameraStateLock) {
            this.mCameraState = cameraState;
            this.mCameraStateLock.notifyAll();
        }
    }

    private static int clamp(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    public static int createCapabilities(int i10, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i10);
        if (cameraCharacteristics == null) {
            return -1;
        }
        StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) cameraCharacteristics.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
        if (streamConfigurationMap == null) {
            Logging.e(TAG, "Failed to create capabilities");
            return -1;
        }
        try {
            Logging.i(TAG, "dump configuration map:" + streamConfigurationMap.toString());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        ArrayList arrayList = new ArrayList(Arrays.asList(streamConfigurationMap.getOutputSizes(35)));
        if ("SM-G9300".equals(Build.MODEL)) {
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (((Size) arrayList.get(i11)).getHeight() >= 720) {
                    arrayList2.add(arrayList.get(i11));
                }
            }
            arrayList = arrayList2;
        }
        String str = "\"id\":" + i10 + ",";
        String valueOf = String.valueOf(15);
        Range[] rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES);
        if (rangeArr != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Range upper : rangeArr) {
                arrayList3.add(upper.getUpper());
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                sb2.append(((Integer) it.next()) + ",");
            }
            if (arrayList3.size() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
            valueOf = sb2.toString();
        }
        String str2 = "";
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            int width = ((Size) arrayList.get(i12)).getWidth();
            int height = ((Size) arrayList.get(i12)).getHeight();
            if (width >= 240 && height >= 240 && (width >= 320 || height >= 320)) {
                String str3 = "{\"w\":" + width + ",\"h\":" + height + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
                if (!str2.isEmpty()) {
                    str2 = str2 + "," + str3;
                } else {
                    str2 = str3;
                }
            }
        }
        VideoCapture.cacheCapability(i10, context, StyleConstants.SpecialSymbols.PLACEHOLDER_START + str + "\"resolution\":" + "[" + str2 + "]," + "\"format\":" + "[" + ("" + VideoCapture.translateToEngineFormat(35)) + "]," + "\"fps\":" + "[" + valueOf + "]}", getCaptureName());
        return 0;
    }

    /* access modifiers changed from: private */
    public int createCaptureRequest() {
        if (this.mPreviewBuilder == null) {
            return -1;
        }
        try {
            if (this.mCaptureSession == null) {
                return 0;
            }
            synchronized (this.mCaptureSessionLock) {
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, (Handler) null);
                }
            }
            return 0;
        } catch (CameraAccessException e10) {
            Logging.e(TAG, "setRepeatingRequest: ", e10);
            return -1;
        } catch (IllegalArgumentException e11) {
            Logging.e(TAG, "setRepeatingRequest: ", e11);
            return -2;
        } catch (SecurityException e12) {
            Logging.e(TAG, "setRepeatingRequest: ", e12);
            return -3;
        } catch (IllegalStateException e13) {
            Logging.e(TAG, "capture:" + e13);
            return -4;
        }
    }

    private Rect cropRegionForZoom(float f10) {
        int width = this.mSensorRect.width() / 2;
        int height = this.mSensorRect.height() / 2;
        int width2 = (int) ((((float) this.mSensorRect.width()) * 0.5f) / f10);
        int height2 = (int) ((((float) this.mSensorRect.height()) * 0.5f) / f10);
        return new Rect(width - width2, height - height2, width + width2, height + height2);
    }

    /* access modifiers changed from: private */
    public int doStartCapture() {
        Range[] rangeArr;
        if (this.mPreviewThread == null) {
            HandlerThread handlerThread = new HandlerThread("CameraPreview");
            this.mPreviewThread = handlerThread;
            handlerThread.start();
        }
        try {
            CaptureRequest.Builder createCaptureRequest = this.mCameraDevice.createCaptureRequest(1);
            this.mPreviewBuilder = createCaptureRequest;
            if (createCaptureRequest == null) {
                Logging.e(TAG, "mPreviewBuilder error");
                return -4;
            }
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics != null && (rangeArr = (Range[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES)) != null) {
                if (this.mPQFirst >= 1) {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                        public int compare(Range<Integer> range, Range<Integer> range2) {
                            return range.getUpper().intValue() - range2.getUpper().intValue();
                        }
                    });
                    Logging.i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length = rangeArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length) {
                            break;
                        }
                        Range range = rangeArr[i10];
                        if (((Integer) range.getUpper()).intValue() >= this.mCaptureFps) {
                            Logging.i(TAG, "set fps :" + range.toString() + " to camera2::PQ first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                            break;
                        }
                        i10++;
                    }
                } else {
                    Arrays.sort(rangeArr, new Comparator<Range<Integer>>() {
                        public int compare(Range<Integer> range, Range<Integer> range2) {
                            return range.getLower().intValue() - range2.getLower().intValue();
                        }
                    });
                    Logging.i(TAG, "sorted fps Ranges List:" + Arrays.toString(rangeArr));
                    int length2 = rangeArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length2) {
                            break;
                        }
                        Range range2 = rangeArr[i11];
                        if (((Integer) range2.getLower()).intValue() >= Math.max(this.mCaptureFps, 15)) {
                            Logging.i(TAG, "set fps :" + range2.toString() + " to camera2::fps first, request:" + this.mCaptureFps);
                            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range2);
                            break;
                        }
                        i11++;
                    }
                }
            }
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_MODE, 1);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 3);
            this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
            setFaceDetect(this.mPreviewBuilder, this.mFaceDetectMode);
            ArrayList arrayList = new ArrayList();
            int i12 = this.mCaptureOutputDataType;
            if (i12 == 1 || i12 == 2) {
                SurfaceTextureHelper create = SurfaceTextureHelper.create("Camera2Tex-" + this.mId, this.mShareContext, 8);
                this.mSurfaceTextureHelper = create;
                if (create == null) {
                    Logging.e(TAG, "Failed to create SurfaceTextureHelper, force fallback to raw data type");
                    this.mCaptureOutputDataType = 0;
                } else {
                    create.getSurfaceTexture().setDefaultBufferSize(this.mCaptureWidth, this.mCaptureHeight);
                    this.mSurfaceTextureHelper.startListening(this);
                    this.mEglContext = this.mSurfaceTextureHelper.getEglContext();
                    Surface surface = new Surface(this.mSurfaceTextureHelper.getSurfaceTexture());
                    this.mTextureOutputSurface = surface;
                    this.mPreviewBuilder.addTarget(surface);
                    arrayList.add(this.mTextureOutputSurface);
                    if (this.mCaptureOutputDataType == 2 && this.mTextureAndRawBufferSynchronizer == null) {
                        this.mTextureAndRawBufferSynchronizer = new VideoCapture.TextureAndRawBufferSynchronizer();
                    }
                }
            }
            int i13 = this.mCaptureOutputDataType;
            if (i13 == 0 || i13 == 2) {
                int bitsPerPixel = ((this.mCaptureWidth * this.mCaptureHeight) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8;
                this.mExpectedRawBufferSize = bitsPerPixel;
                this.mCaptureData = new byte[bitsPerPixel];
                synchronized (this.mImageReaderLock) {
                    this.mImageReader = ImageReader.newInstance(this.mCaptureWidth, this.mCaptureHeight, this.mCaptureFormat, 2);
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mImageReader.setOnImageAvailableListener(new ImageReaderListener(), handler);
                }
                Surface surface2 = this.mImageReader.getSurface();
                this.mPreviewBuilder.addTarget(surface2);
                arrayList.add(surface2);
            }
            try {
                this.mCameraDevice.createCaptureSession(arrayList, new CaptureSessionListener(), (Handler) null);
                return 0;
            } catch (CameraAccessException e10) {
                Logging.e(TAG, "createCaptureSession :", e10);
                return -1;
            } catch (IllegalArgumentException e11) {
                Logging.e(TAG, "createCaptureSession :", e11);
                return -2;
            } catch (SecurityException e12) {
                Logging.e(TAG, "createCaptureSession :", e12);
                return -3;
            }
        } catch (CameraAccessException e13) {
            Logging.e(TAG, "createCaptureRequest: ", e13);
            return -1;
        } catch (IllegalArgumentException e14) {
            Logging.e(TAG, "createCaptureRequest: ", e14);
            return -2;
        } catch (SecurityException e15) {
            Logging.e(TAG, "createCaptureRequest ", e15);
            return -3;
        }
    }

    /* access modifiers changed from: private */
    public int doStopCapture() {
        int i10;
        Logging.i(TAG, "doStopCapture");
        synchronized (this.mCaptureSessionLock) {
            HandlerThread handlerThread = this.mPreviewThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.mPreviewThread = null;
            }
            i10 = -1;
            try {
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.abortCaptures();
                    this.mCaptureSession = null;
                }
                i10 = 0;
            } catch (CameraAccessException e10) {
                Logging.e(TAG, "abortCaptures: ", e10);
            } catch (IllegalStateException e11) {
                Logging.e(TAG, "abortCaptures: ", e11);
            } catch (IllegalArgumentException e12) {
                Logging.e(TAG, "abortCaptures: ", e12);
            } catch (Exception e13) {
                Logging.e(TAG, "abortCaptures: ", e13);
            }
        }
        if (this.mImageReader != null) {
            synchronized (this.mImageReaderLock) {
                ImageReader imageReader = this.mImageReader;
                if (imageReader != null) {
                    imageReader.setOnImageAvailableListener((ImageReader.OnImageAvailableListener) null, (Handler) null);
                    this.mImageReader.close();
                    this.mImageReader = null;
                }
            }
        }
        AgoraVideoDebugger.reset();
        this.mDroppedTextureBufferCount = 0;
        VideoCapture.TextureAndRawBufferSynchronizer textureAndRawBufferSynchronizer = this.mTextureAndRawBufferSynchronizer;
        if (textureAndRawBufferSynchronizer != null) {
            textureAndRawBufferSynchronizer.reset();
        }
        SurfaceTextureHelper surfaceTextureHelper = this.mSurfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.stopListening();
            this.mSurfaceTextureHelper.dispose();
            this.mSurfaceTextureHelper = null;
            this.mEglContext = null;
        }
        Surface surface = this.mTextureOutputSurface;
        if (surface != null) {
            surface.release();
            this.mTextureOutputSurface = null;
        }
        CameraDevice cameraDevice = this.mCameraDevice;
        if (cameraDevice != null) {
            cameraDevice.close();
            this.mCameraDevice = null;
        }
        return i10;
    }

    private static CameraCharacteristics getCameraCharacteristics(Context context, int i10) {
        if (i10 == 0 || i10 == 1 || i10 == 2) {
            try {
                return ((CameraManager) context.getSystemService("camera")).getCameraCharacteristics(Integer.toString(i10));
            } catch (CameraAccessException e10) {
                Logging.i(TAG, "getNumberOfCameras: getCameraIdList(): " + e10);
                return null;
            } catch (Exception e11) {
                Logging.i(TAG, "getNumberOfCameras: got exception: " + e11);
                return null;
            }
        } else {
            Logging.i(TAG, "getCameraCharacteristics error,  camera id: " + i10);
            return null;
        }
    }

    static String getCaptureName() {
        return "camera2";
    }

    private int getFrameOrientation() {
        int checkOrientation = checkOrientation();
        if (!this.mIsCameraFacingFront) {
            checkOrientation = 360 - checkOrientation;
        }
        return (getSensorOrientation(this.mId, this.mContext) + checkOrientation) % 360;
    }

    public static int getFrontCameraIndex(Context context) {
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        try {
            String[] cameraIdList = cameraManager.getCameraIdList();
            int length = cameraIdList.length;
            int i10 = 0;
            while (i10 < length) {
                String str = cameraIdList[i10];
                Integer num = (Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING);
                if (num == null || num.intValue() != 0) {
                    i10++;
                } else {
                    Logging.d(TAG, "getFrontCameraIndex str= " + str + ", int = " + Integer.parseInt(str));
                    return Integer.parseInt(str);
                }
            }
        } catch (Exception e10) {
            Logging.e(TAG, "getFrontCameraIndex: ", e10);
        }
        return 0;
    }

    static String getName(int i10, Context context) {
        String str;
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i10);
        if (cameraCharacteristics == null) {
            return null;
        }
        int intValue = ((Integer) cameraCharacteristics.get(CameraCharacteristics.LENS_FACING)).intValue();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("camera2 ");
        sb2.append(i10);
        sb2.append(", facing ");
        if (intValue == 0) {
            str = "front";
        } else {
            str = "back";
        }
        sb2.append(str);
        return sb2.toString();
    }

    static int getNumberOfCameras(Context context) {
        try {
            int length = ((CameraManager) context.getSystemService("camera")).getCameraIdList().length;
            Logging.i(TAG, "VideoCaptureCamera2 listCount:" + length);
            return length;
        } catch (Exception e10) {
            Logging.e(TAG, "getNumberOfCameras: getCameraIdList(): ", e10);
            return 0;
        }
    }

    static int getSensorOrientation(int i10, Context context) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i10);
        if (cameraCharacteristics == null) {
            return -1;
        }
        return ((Integer) cameraCharacteristics.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
    }

    static boolean isCameraFacingFront(Context context, int i10) {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i10);
        if (cameraCharacteristics == null) {
            return true;
        }
        Integer num = 0;
        return num.equals(cameraCharacteristics.get(CameraCharacteristics.LENS_FACING));
    }

    static boolean isLegacyDevice(Context context, int i10) {
        try {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(context, i10);
            if (cameraCharacteristics == null || ((Integer) cameraCharacteristics.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL)).intValue() == 2) {
                return true;
            }
            return false;
        } catch (Throwable unused) {
            Logging.w(TAG, "this is a legacy camera device");
            return true;
        }
    }

    private boolean isMeteringAreaAFSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Integer) cameraCharacteristics.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() >= 1) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isSupported(int i10, int[] iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static void readImageIntoBuffer(Image image, byte[] bArr) {
        int i10;
        int i11;
        byte[] bArr2 = bArr;
        int width = image.getWidth();
        int height = image.getHeight();
        Image.Plane[] planes = image.getPlanes();
        int i12 = 1;
        if (usingLibyuv) {
            Image.Plane plane = planes[0];
            Image.Plane plane2 = planes[1];
            Image.Plane plane3 = planes[2];
            if (VideoCapture.ConvertFrameToI420(width, height, plane.getBuffer(), plane.getRowStride(), plane2.getBuffer(), plane3.getBuffer(), plane2.getRowStride(), plane2.getPixelStride(), bArr) != 0) {
                Logging.w(TAG, "readImageIntoBuffer: native convert I420 failed, using java method instead");
            } else {
                return;
            }
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < planes.length) {
            ByteBuffer buffer = planes[i13].getBuffer();
            if (buffer == null) {
                Logging.e(TAG, "plane " + i13 + " buffer is null ");
                return;
            }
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
            if (pixelStride == i12 && rowStride == i10) {
                int i15 = i10 * i11;
                buffer.get(bArr2, i14, i15);
                i14 += i15;
            } else {
                byte[] bArr3 = new byte[rowStride];
                for (int i16 = 0; i16 < i11 - 1; i16++) {
                    buffer.get(bArr3, 0, rowStride);
                    int i17 = 0;
                    while (i17 < i10) {
                        bArr2[i14] = bArr3[i17 * pixelStride];
                        i17++;
                        i14++;
                    }
                }
                buffer.get(bArr3, 0, Math.min(rowStride, buffer.remaining()));
                int i18 = 0;
                while (i18 < i10) {
                    bArr2[i14] = bArr3[i18 * pixelStride];
                    i18++;
                    i14++;
                }
            }
            i13++;
            i12 = 1;
        }
    }

    private void setExposureCompensation_l(int i10) {
        Logging.i(TAG, "setExposureCompensation:" + i10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics != null) {
            Rational rational = (Rational) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_STEP);
            Range range = (Range) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
            int intValue = ((Integer) range.getUpper()).intValue();
            int intValue2 = ((Integer) range.getLower()).intValue();
            Logging.i(TAG, "compensation step=" + rational + ", min=" + intValue2 + ", max=" + intValue);
            if (i10 > intValue) {
                i10 = intValue;
            }
            if (i10 >= intValue2) {
                intValue2 = i10;
            }
            if (this.mPreviewThread != null && this.mPreviewBuilder != null && this.mCaptureSession != null) {
                synchronized (this.mCameraStateLock) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        Handler handler = new Handler(this.mPreviewThread.getLooper());
                        int intValue3 = ((Integer) this.mPreviewBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)).intValue();
                        Logging.i(TAG, "bf cur index=" + intValue3);
                        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(intValue2));
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                            int intValue4 = ((Integer) this.mPreviewBuilder.get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION)).intValue();
                            Logging.i(TAG, "af cur index=" + intValue4 + ", ev=" + ((intValue4 * rational.getNumerator()) / rational.getDenominator()));
                        } catch (CameraAccessException e10) {
                            e10.printStackTrace();
                        } catch (IllegalStateException e11) {
                            e11.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    private void setFaceDetect(CaptureRequest.Builder builder, int i10) {
        if (!this.mFaceDetectSupported) {
            return;
        }
        if (this.mIsAutoFaceFocusEnabled || this.faceDistaneEnabled) {
            builder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(i10));
        }
    }

    private static void setUsingLibyuv(boolean z10) {
        usingLibyuv = z10;
    }

    /* access modifiers changed from: private */
    public void startNormalPreview() {
        if (this.mPreviewBuilder != null && this.mPreviewThread != null && this.mCaptureSession != null) {
            try {
                synchronized (this.mCaptureSessionLock) {
                    CaptureRequest.Builder builder = this.mPreviewBuilder;
                    if (!(builder == null || this.mPreviewThread == null || this.mCaptureSession == null)) {
                        builder.set(CaptureRequest.CONTROL_AF_MODE, 3);
                        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                    }
                }
            } catch (CameraAccessException e10) {
                Logging.e(TAG, "setRepeatingRequest failed, error message : " + e10.getMessage());
            }
        }
    }

    private int toCamera2ABMode(int i10) {
        if (i10 < 0 || i10 > 3) {
            return 3;
        }
        return i10;
    }

    private int toCamera2EdgeEnhanceMode(int i10) {
        if (i10 < 0 || i10 > 3) {
            return 0;
        }
        return i10;
    }

    private int toCamera2NoiseMode(int i10) {
        if (i10 < 0 || i10 > 4) {
            return 0;
        }
        return i10;
    }

    private int toCamera2VideoStabilityMode(int i10) {
        if (i10 < 0 || i10 > 1) {
            return 0;
        }
        return i10;
    }

    /* access modifiers changed from: private */
    public int tryOpenCamera() {
        try {
            this.mManager.openCamera(Integer.toString(this.mId), new CrStateListener(), this.mStateHandler);
            return 0;
        } catch (CameraAccessException e10) {
            Logging.e(TAG, "allocate: manager.openCamera: ", e10);
            return -1;
        } catch (IllegalArgumentException e11) {
            Logging.e(TAG, "allocate: manager.openCamera: ", e11);
            return -2;
        } catch (SecurityException e12) {
            Logging.e(TAG, "allocate: manager.openCamera: ", e12);
            return -3;
        } catch (Exception e13) {
            Logging.e(TAG, "unknown error", e13);
            return -4;
        }
    }

    public int UnRegisterNativeHandle() {
        this.mNativeVideoCaptureDeviceAndroid = 0;
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        if (r0 != null) goto L_0x001f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001e, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002b, code lost:
        if (io.agora.rtc.video.VideoCapture.fetchCapability(r8.mId, r8.mContext, getCaptureName()) != null) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        createCapabilities(r8.mId, r8.mContext);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        r1 = r8.mNativeVideoCaptureDeviceAndroid;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
        if (r1 == 0) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x003c, code lost:
        r8.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(r1);
        r8.faceDistaneEnabled = isFaceDetectionEnabled(r8.mNativeVideoCaptureDeviceAndroid);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        r8.mCameraNativeOrientation = ((java.lang.Integer) r0.get(android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION)).intValue();
        r8.mManager = (android.hardware.camera2.CameraManager) r8.mContext.getSystemService("camera");
        r1 = (int[]) r0.get(android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES);
        r0 = ((java.lang.Integer) r0.get(android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        if (r1.length <= 1) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007d, code lost:
        if (r0 <= 0) goto L_0x0095;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007f, code lost:
        r8.mFaceDetectSupported = true;
        r2 = r1.length;
        r5 = 0;
        r6 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0084, code lost:
        if (r5 >= r2) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0086, code lost:
        r6 = r6 + r1[r5];
        r5 = r5 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008e, code lost:
        if ((r6 % 2) == 0) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0090, code lost:
        r8.mFaceDetectMode = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0093, code lost:
        r8.mFaceDetectMode = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0095, code lost:
        io.agora.rtc.internal.Logging.i(TAG, "allocate() face detection: " + r8.mFaceDetectMode + com.pokerstars.mpbba.impl.styler.StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r0 + com.pokerstars.mpbba.impl.styler.StyleConstants.SpecialSymbols.STRING_ARRAY_DELIM_REGEX + r8.mFaceDetectSupported);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00c1, code lost:
        if (r8.mCameraStateThread != null) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00c3, code lost:
        r0 = new android.os.HandlerThread("CameraCallbackThread");
        r8.mCameraStateThread = r0;
        r0.start();
        r8.mStateHandler = new android.os.Handler(r8.mCameraStateThread.getLooper());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00dc, code lost:
        r8.mManager.registerAvailabilityCallback(r8.mAvailabilityCallback, r8.mStateHandler);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00e5, code lost:
        return 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        r0 = getCameraCharacteristics(r8.mContext, r8.mId);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int allocate() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.mCameraStateLock
            monitor-enter(r0)
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r1 = r8.mCameraState     // Catch:{ all -> 0x00e6 }
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r2 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING     // Catch:{ all -> 0x00e6 }
            r3 = -1
            if (r1 != r2) goto L_0x0013
            java.lang.String r1 = "CAMERA2"
            java.lang.String r2 = "allocate() invoked while Camera is busy opening/configuring"
            io.agora.rtc.internal.Logging.e(r1, r2)     // Catch:{ all -> 0x00e6 }
            monitor-exit(r0)     // Catch:{ all -> 0x00e6 }
            return r3
        L_0x0013:
            monitor-exit(r0)     // Catch:{ all -> 0x00e6 }
            android.content.Context r0 = r8.mContext
            int r1 = r8.mId
            android.hardware.camera2.CameraCharacteristics r0 = getCameraCharacteristics(r0, r1)
            if (r0 != 0) goto L_0x001f
            return r3
        L_0x001f:
            int r1 = r8.mId
            android.content.Context r2 = r8.mContext
            java.lang.String r3 = getCaptureName()
            java.lang.String r1 = io.agora.rtc.video.VideoCapture.fetchCapability(r1, r2, r3)
            if (r1 != 0) goto L_0x0034
            int r1 = r8.mId
            android.content.Context r2 = r8.mContext
            createCapabilities(r1, r2)
        L_0x0034:
            long r1 = r8.mNativeVideoCaptureDeviceAndroid
            r3 = 0
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L_0x004a
            boolean r1 = r8.isAutoFaceFocusEnabled(r1)
            r8.mIsAutoFaceFocusEnabled = r1
            long r1 = r8.mNativeVideoCaptureDeviceAndroid
            boolean r1 = r8.isFaceDetectionEnabled(r1)
            r8.faceDistaneEnabled = r1
        L_0x004a:
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.SENSOR_ORIENTATION
            java.lang.Object r1 = r0.get(r1)
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r8.mCameraNativeOrientation = r1
            android.content.Context r1 = r8.mContext
            java.lang.String r2 = "camera"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.hardware.camera2.CameraManager r1 = (android.hardware.camera2.CameraManager) r1
            r8.mManager = r1
            android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_AVAILABLE_FACE_DETECT_MODES
            java.lang.Object r1 = r0.get(r1)
            int[] r1 = (int[]) r1
            android.hardware.camera2.CameraCharacteristics$Key r2 = android.hardware.camera2.CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r2 = r1.length
            r3 = 0
            r4 = 1
            if (r2 <= r4) goto L_0x0095
            if (r0 <= 0) goto L_0x0095
            r8.mFaceDetectSupported = r4
            int r2 = r1.length
            r5 = 0
            r6 = 0
        L_0x0084:
            if (r5 >= r2) goto L_0x008c
            r7 = r1[r5]
            int r6 = r6 + r7
            int r5 = r5 + 1
            goto L_0x0084
        L_0x008c:
            r1 = 2
            int r6 = r6 % r1
            if (r6 == 0) goto L_0x0093
            r8.mFaceDetectMode = r4
            goto L_0x0095
        L_0x0093:
            r8.mFaceDetectMode = r1
        L_0x0095:
            java.lang.String r1 = "CAMERA2"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "allocate() face detection: "
            r2.append(r4)
            int r4 = r8.mFaceDetectMode
            r2.append(r4)
            java.lang.String r4 = " "
            r2.append(r4)
            r2.append(r0)
            java.lang.String r0 = " "
            r2.append(r0)
            boolean r0 = r8.mFaceDetectSupported
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            io.agora.rtc.internal.Logging.i(r1, r0)
            android.os.HandlerThread r0 = r8.mCameraStateThread
            if (r0 != 0) goto L_0x00dc
            android.os.HandlerThread r0 = new android.os.HandlerThread
            java.lang.String r1 = "CameraCallbackThread"
            r0.<init>(r1)
            r8.mCameraStateThread = r0
            r0.start()
            android.os.Handler r0 = new android.os.Handler
            android.os.HandlerThread r1 = r8.mCameraStateThread
            android.os.Looper r1 = r1.getLooper()
            r0.<init>(r1)
            r8.mStateHandler = r0
        L_0x00dc:
            android.hardware.camera2.CameraManager r0 = r8.mManager
            android.hardware.camera2.CameraManager$AvailabilityCallback r1 = r8.mAvailabilityCallback
            android.os.Handler r2 = r8.mStateHandler
            r0.registerAvailabilityCallback(r1, r2)
            return r3
        L_0x00e6:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00e6 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.allocate():int");
    }

    public void deallocate() {
        CameraManager cameraManager = this.mManager;
        if (cameraManager != null) {
            cameraManager.unregisterAvailabilityCallback(this.mAvailabilityCallback);
            HandlerThread handlerThread = this.mCameraStateThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.mCameraStateThread = null;
                this.mStateHandler = null;
            }
        }
    }

    public float getMaxZoom() {
        if (this.mMaxZoom <= 0.0f) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.w(TAG, "warning cameraCharacteristics is null");
                return -1.0f;
            }
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        return this.mMaxZoom;
    }

    public boolean isAutoFaceFocusSupported() {
        if (!isFocusSupported()) {
            return false;
        }
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Integer) cameraCharacteristics.get(CameraCharacteristics.STATISTICS_INFO_MAX_FACE_COUNT)).intValue() > 0) {
            return true;
        } else {
            return false;
        }
    }

    public boolean isExposureSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                Logging.d(TAG, "isExposureSupported AE mode = " + iArr[i10]);
                if (1 == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isFocusSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr != null) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                if (1 == i10) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isTorchSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        }
        Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public boolean isZoomSupported() {
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return false;
        } else if (((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue() > 1.0f) {
            return true;
        } else {
            return false;
        }
    }

    public void onTextureFrameAvailable(int i10, float[] fArr, long j10) {
        int frameOrientation = getFrameOrientation();
        if (this.mIsCameraFacingFront) {
            fArr = RendererCommon.multiplyMatrices(fArr, RendererCommon.horizontalFlipMatrix());
        }
        VideoFrame.TextureBuffer createTextureBuffer = this.mSurfaceTextureHelper.createTextureBuffer(this.mCaptureWidth, this.mCaptureHeight, RendererCommon.convertMatrixToAndroidGraphicsMatrix(RendererCommon.rotateTextureMatrix(fArr, (float) (360 - frameOrientation))));
        onTextureBufferAvailable(createTextureBuffer, frameOrientation, j10);
        createTextureBuffer.release();
    }

    public int setAntiBandingMode(int i10) {
        this.mAntiBandingMode = toCamera2ABMode(i10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        int i11 = this.mAntiBandingMode;
        int[] iArr = (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AE_AVAILABLE_ANTIBANDING_MODES);
        if (iArr.length > 0) {
            for (int i12 : iArr) {
                if (i12 == i11) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        synchronized (this.mCaptureSessionLock) {
                            if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                                Handler handler = new Handler(this.mPreviewThread.getLooper());
                                this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, Integer.valueOf(i11));
                                try {
                                    this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                                    return 0;
                                } catch (CameraAccessException e10) {
                                    e10.printStackTrace();
                                    Logging.i(TAG, "AgoraVideo set anti-banding = " + i11);
                                    return 0;
                                } catch (IllegalStateException e11) {
                                    e11.printStackTrace();
                                    Logging.i(TAG, "AgoraVideo set anti-banding = " + i11);
                                    return 0;
                                }
                            }
                        }
                    }
                    Logging.i(TAG, "AgoraVideo set anti-banding = " + i11);
                    return 0;
                }
            }
        }
        Logging.i(TAG, "not supported anti-banding = " + i11);
        return -1;
    }

    public int setAutoFaceFocus(boolean z10) {
        boolean z11;
        Object obj;
        if (this.mIsAutoFaceFocusEnabled != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mIsAutoFaceFocusEnabled = z10;
        if (!this.mFaceDetectSupported || !z11) {
            Logging.w(TAG, "face detect no change");
        } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || (obj = this.mCaptureSessionLock) == null)) {
            synchronized (obj) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    if (this.mIsAutoFaceFocusEnabled) {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                    } else if (this.faceDistaneEnabled) {
                        Logging.w(TAG, "face detect did not turn off due to faceDistance on");
                        return 0;
                    } else {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                    }
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        return 0;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public int setCaptureFormat(int i10, int i11, boolean z10) {
        Logging.i(TAG, "setCaptureFormat: " + i10 + " type: " + i11 + " force texture oes: " + z10);
        VideoCapture.FORCE_TEXTURE_OES = z10;
        this.mCaptureOutputDataType = VideoCapture.translateToCaptureOutputDataType(i11);
        if (VideoCapture.translateToAndroidFormat(i10) == this.mCaptureFormat) {
            return 0;
        }
        Logging.e(TAG, "For camera2 api, only YUV_420_888 format are supported");
        return -1;
    }

    public int setEdgeEnhanceMode(int i10) {
        this.mEdgeEnhanceMode = toCamera2EdgeEnhanceMode(i10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mEdgeEnhanceMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.EDGE_AVAILABLE_EDGE_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.EDGE_MODE, Integer.valueOf(this.mEdgeEnhanceMode));
                    try {
                        Logging.i(TAG, "setEdgeEnhanceMode = " + i10);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        Logging.e(TAG, "not supported EdgeEnhance Mode = " + i10);
                        return -1;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        Logging.e(TAG, "not supported EdgeEnhance Mode = " + i10);
                        return -1;
                    }
                }
            }
        }
        Logging.e(TAG, "not supported EdgeEnhance Mode = " + i10);
        return -1;
    }

    public int setExposure(float f10, float f11, boolean z10) {
        int i10;
        int i11;
        float f12 = f10;
        float f13 = f11;
        Logging.d(TAG, "setExposure called camera api2");
        if (f12 < 0.0f || f12 > 1.0f || f13 < 0.0f || f13 > 1.0f) {
            Logging.e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.d(TAG, "setExposure mPreviewBuilder is null");
            return -1;
        }
        double d10 = (double) f12;
        double d11 = (double) f13;
        Rect rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION);
        if (rect == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Logging.d(TAG, "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i12 = this.mCaptureHeight;
        int i13 = width * i12;
        int i14 = this.mCaptureWidth;
        if (i13 > height * i14) {
            int i15 = (i14 * height) / i12;
            i11 = (int) (((double) (((float) (width - i15)) / 2.0f)) + (d10 * ((double) i15)));
            i10 = (int) (d11 * ((double) height));
        } else {
            int i16 = (i12 * width) / i14;
            i11 = (int) (d10 * ((double) width));
            i10 = (int) (((double) (((float) (height - i16)) / 2.0f)) + (d11 * ((double) i16)));
        }
        Rect rect2 = new Rect();
        double d12 = (double) i11;
        double d13 = ((double) width) * 0.05d;
        rect2.left = clamp((int) (d12 - d13), 0, width);
        rect2.right = clamp((int) (d12 + d13), 0, width);
        double d14 = (double) i10;
        double d15 = 0.05d * ((double) height);
        rect2.top = clamp((int) (d14 - d15), 0, height);
        rect2.bottom = clamp((int) (d14 + d15), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        if (this.mCaptureSession != null) {
            synchronized (this.mCaptureSessionLock) {
                CameraCaptureSession cameraCaptureSession = this.mCaptureSession;
                if (cameraCaptureSession != null) {
                    try {
                        cameraCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), (CameraCaptureSession.CaptureCallback) null, (Handler) null);
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        return -1;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        return -1;
                    }
                }
            }
        }
        long j10 = this.mNativeVideoCaptureDeviceAndroid;
        if (j10 == 0) {
            return 0;
        }
        NotifyCameraExposureAreaChanged(f10, f11, 0.0f, 0.0f, j10);
        return 0;
    }

    public int setExposureCompensation(int i10) {
        setExposureCompensation_l(i10);
        return 0;
    }

    public int setFaceDetection(boolean z10) {
        boolean z11;
        if (this.faceDistaneEnabled != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.faceDistaneEnabled = z10;
        if (!this.mFaceDetectSupported || !z11) {
            Logging.w(TAG, "face detect no change");
        } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    if (this.faceDistaneEnabled) {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, Integer.valueOf(this.mFaceDetectMode));
                    } else if (this.mIsAutoFaceFocusEnabled) {
                        Logging.w(TAG, "face detect did not turn off due to autoFocus on");
                        return 0;
                    } else {
                        this.mPreviewBuilder.set(CaptureRequest.STATISTICS_FACE_DETECT_MODE, 0);
                    }
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        return 0;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        return 0;
                    }
                }
            }
        }
        return 0;
    }

    public int setFocus(float f10, float f11, boolean z10) {
        Rect rect;
        int i10;
        int i11;
        float f12 = f10;
        float f13 = f11;
        if (f12 < 0.0f || f12 > 1.0f || f13 < 0.0f || f13 > 1.0f) {
            Logging.e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        CaptureRequest.Builder builder = this.mPreviewBuilder;
        if (builder == null) {
            Logging.d(TAG, "setFocus mPreviewBuilder is null");
            return -1;
        }
        double d10 = (double) f12;
        double d11 = (double) f13;
        if (builder == null || (rect = (Rect) builder.get(CaptureRequest.SCALER_CROP_REGION)) == null) {
            return -1;
        }
        int width = rect.width();
        int height = rect.height();
        Log.d("test", "crop width = " + width + " crop height = " + height + " capture width = " + this.mCaptureWidth + " capture height = " + this.mCaptureHeight);
        int i12 = this.mCaptureHeight;
        int i13 = width * i12;
        int i14 = this.mCaptureWidth;
        if (i13 > height * i14) {
            int i15 = (i14 * height) / i12;
            i11 = (int) (((double) (((float) (width - i15)) / 2.0f)) + (d10 * ((double) i15)));
            i10 = (int) (d11 * ((double) height));
        } else {
            int i16 = (i12 * width) / i14;
            i11 = (int) (d10 * ((double) width));
            i10 = (int) (((double) (((float) (height - i16)) / 2.0f)) + (d11 * ((double) i16)));
        }
        Rect rect2 = new Rect();
        double d12 = (double) i11;
        double d13 = ((double) width) * 0.05d;
        rect2.left = clamp((int) (d12 - d13), 0, width);
        rect2.right = clamp((int) (d12 + d13), 0, width);
        double d14 = (double) i10;
        double d15 = 0.05d * ((double) height);
        rect2.top = clamp((int) (d14 - d15), 0, height);
        rect2.bottom = clamp((int) (d14 + d15), 0, height);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{new MeteringRectangle(rect2, 1000)});
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_MODE, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        this.mPreviewBuilder.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        if (!(this.mPreviewThread == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mCaptureSession == null)) {
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mAfCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        return -1;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        return -1;
                    }
                }
            }
            long j10 = this.mNativeVideoCaptureDeviceAndroid;
            if (j10 != 0) {
                NotifyCameraFocusAreaChanged(f10, f11, 0.0f, 0.0f, j10);
                return 0;
            }
        }
        return 0;
    }

    public int setNoiseReductionMode(int i10) {
        this.mNoiseReductionMode = toCamera2NoiseMode(i10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mNoiseReductionMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.NOISE_REDUCTION_AVAILABLE_NOISE_REDUCTION_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(this.mNoiseReductionMode));
                    try {
                        Logging.i(TAG, "setNoiseReductionMode = " + i10);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        Logging.e(TAG, "not supported NoiseReductionMode = " + i10);
                        return -1;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        Logging.e(TAG, "not supported NoiseReductionMode = " + i10);
                        return -1;
                    }
                }
            }
        }
        Logging.e(TAG, "not supported NoiseReductionMode = " + i10);
        return -1;
    }

    public int setTorchMode(boolean z10) {
        boolean z11;
        Log.d("flash", "setFlashMode isTorchOn " + z10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            Logging.w(TAG, "warning cameraCharacteristics is null");
            return -1;
        } else if (this.mPreviewBuilder == null) {
            return -1;
        } else {
            Boolean bool = (Boolean) cameraCharacteristics.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            if (bool == null) {
                z11 = false;
            } else {
                z11 = bool.booleanValue();
            }
            if (!z11) {
                Logging.w(TAG, "flash is not supported");
            } else if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                synchronized (this.mCaptureSessionLock) {
                    if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                        Handler handler = new Handler(this.mPreviewThread.getLooper());
                        if (z10) {
                            this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 2);
                        } else {
                            this.mPreviewBuilder.set(CaptureRequest.FLASH_MODE, 0);
                        }
                        try {
                            this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), (CameraCaptureSession.CaptureCallback) null, handler);
                            return 0;
                        } catch (CameraAccessException e10) {
                            e10.printStackTrace();
                            return -1;
                        } catch (IllegalStateException e11) {
                            e11.printStackTrace();
                            return -1;
                        }
                    }
                }
            }
            return -1;
        }
    }

    public int setVideoStabilityMode(int i10) {
        this.mVideoStabilityMode = toCamera2VideoStabilityMode(i10);
        CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
        if (cameraCharacteristics == null) {
            return -1;
        }
        if (!(!isSupported(this.mVideoStabilityMode, (int[]) cameraCharacteristics.get(CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES)) || this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
                    Handler handler = new Handler(this.mPreviewThread.getLooper());
                    this.mPreviewBuilder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, Integer.valueOf(this.mVideoStabilityMode));
                    try {
                        Logging.i(TAG, "setVideoStabilityMode = " + i10);
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, handler);
                        return 0;
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        Logging.e(TAG, "not supported VideoStability Mode = " + i10);
                        return -1;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        Logging.e(TAG, "not supported VideoStability Mode = " + i10);
                        return -1;
                    }
                }
            }
        }
        Logging.e(TAG, "not supported VideoStability Mode = " + i10);
        return -1;
    }

    public int setZoom(float f10) {
        boolean z10;
        CaptureRequest.Builder builder;
        Log.d("zoom", "setCameraZoom api2 called zoomValue =" + f10);
        if (this.mPreviewBuilder == null) {
            Logging.d(TAG, "setZoom mPreviewBuilder is null");
            return -1;
        }
        if (this.mSensorRect == null) {
            CameraCharacteristics cameraCharacteristics = getCameraCharacteristics(this.mContext, this.mId);
            if (cameraCharacteristics == null) {
                Logging.w(TAG, "warning cameraCharacteristics is null");
                return -1;
            }
            this.mSensorRect = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
            this.mMaxZoom = ((Float) cameraCharacteristics.get(CameraCharacteristics.SCALER_AVAILABLE_MAX_DIGITAL_ZOOM)).floatValue();
        }
        if (Math.abs(this.mMaxZoom - 1.0f) < 0.001f) {
            Logging.w(TAG, "Camera " + this.mId + " does not support camera zoom");
            return -1;
        }
        this.mCurZoomRatio = f10;
        if (f10 < 1.0f || f10 > this.mMaxZoom || f10 == this.mLastZoomRatio) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return -2;
        }
        Rect cropRegionForZoom = cropRegionForZoom(f10);
        if (!(this.mPreviewThread == null || this.mPreviewBuilder == null || this.mCaptureSession == null)) {
            synchronized (this.mCaptureSessionLock) {
                if (!(this.mPreviewThread == null || (builder = this.mPreviewBuilder) == null || this.mCaptureSession == null)) {
                    builder.set(CaptureRequest.SCALER_CROP_REGION, cropRegionForZoom);
                    this.mLastZoomRatio = this.mCurZoomRatio;
                    try {
                        this.mCaptureSession.setRepeatingRequest(this.mPreviewBuilder.build(), this.mCaptureCallback, new Handler(this.mPreviewThread.getLooper()));
                    } catch (CameraAccessException e10) {
                        e10.printStackTrace();
                        return -3;
                    } catch (IllegalStateException e11) {
                        e11.printStackTrace();
                        return -4;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0052, code lost:
        changeCameraStateAndNotify(io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING);
        r4 = tryOpenCamera();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005b, code lost:
        if (r4 == 0) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005d, code lost:
        changeCameraStateAndNotify(io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0062, code lost:
        return r4;
     */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x004e A[Catch:{ InterruptedException -> 0x0043 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int startCapture(int r4, int r5, int r6) {
        /*
            r3 = this;
            java.lang.String r0 = "CAMERA2"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "startCapture, w="
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = ", h="
            r1.append(r2)
            r1.append(r5)
            java.lang.String r2 = ", fps="
            r1.append(r2)
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            io.agora.rtc.internal.Logging.i(r0, r1)
            r3.mCaptureWidth = r4
            r3.mCaptureHeight = r5
            r3.mCaptureFps = r6
            java.lang.Object r4 = r3.mCameraStateLock
            monitor-enter(r4)
        L_0x002f:
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r5 = r3.mCameraState     // Catch:{ all -> 0x0063 }
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r6 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STARTED     // Catch:{ all -> 0x0063 }
            if (r5 == r6) goto L_0x004c
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r0 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.EVICTED     // Catch:{ all -> 0x0063 }
            if (r5 == r0) goto L_0x004c
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r0 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED     // Catch:{ all -> 0x0063 }
            if (r5 == r0) goto L_0x004c
            java.lang.Object r5 = r3.mCameraStateLock     // Catch:{ InterruptedException -> 0x0043 }
            r5.wait()     // Catch:{ InterruptedException -> 0x0043 }
            goto L_0x002f
        L_0x0043:
            r5 = move-exception
            java.lang.String r6 = "CAMERA2"
            java.lang.String r0 = "CaptureStartedEvent: "
            io.agora.rtc.internal.Logging.e(r6, r0, r5)     // Catch:{ all -> 0x0063 }
            goto L_0x002f
        L_0x004c:
            if (r5 != r6) goto L_0x0051
            r5 = 0
            monitor-exit(r4)     // Catch:{ all -> 0x0063 }
            return r5
        L_0x0051:
            monitor-exit(r4)     // Catch:{ all -> 0x0063 }
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r4 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.OPENING
            r3.changeCameraStateAndNotify(r4)
            int r4 = r3.tryOpenCamera()
            if (r4 == 0) goto L_0x0062
            io.agora.rtc.video.VideoCaptureCamera2$CameraState r5 = io.agora.rtc.video.VideoCaptureCamera2.CameraState.STOPPED
            r3.changeCameraStateAndNotify(r5)
        L_0x0062:
            return r4
        L_0x0063:
            r5 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x0063 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera2.startCapture(int, int, int):int");
    }

    public int stopCapture() {
        CameraState cameraState;
        synchronized (this.mCameraStateLock) {
            while (true) {
                cameraState = this.mCameraState;
                if (cameraState != CameraState.STARTED && cameraState != CameraState.EVICTED && cameraState != CameraState.STOPPED) {
                    try {
                        this.mCameraStateLock.wait();
                    } catch (InterruptedException e10) {
                        Logging.e(TAG, "CaptureStartedEvent: ", e10);
                    }
                }
            }
            if (cameraState == CameraState.EVICTED) {
                this.mCameraState = CameraState.STOPPED;
            }
            CameraState cameraState2 = this.mCameraState;
            CameraState cameraState3 = CameraState.STOPPED;
            if (cameraState2 == cameraState3) {
                return 0;
            }
            doStopCapture();
            changeCameraStateAndNotify(cameraState3);
            return 0;
        }
    }
}
