package io.agora.rtc.video;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.google.android.exoplayer2.C;
import com.google.logging.type.LogSeverity;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.gl.RendererCommon;
import io.agora.rtc.gl.SurfaceTextureHelper;
import io.agora.rtc.gl.VideoFrame;
import io.agora.rtc.internal.DeviceUtils;
import io.agora.rtc.internal.Logging;
import io.agora.rtc.utils.ThreadUtils;
import io.agora.rtc.video.VideoCapture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;

public class VideoCaptureCamera extends VideoCapture implements Camera.PreviewCallback, SurfaceTextureHelper.OnTextureFrameAvailableListener {
    private static final long CAMERA_OPEN_REQUEST_INTERVAL = 2000;
    private static final int NUM_OF_CAPTURE_BUFFERS = 3;
    private static final String TAG = "CAMERA1";
    private static final boolean VERBOSE = false;
    private int[] distanceArray = null;
    /* access modifiers changed from: private */
    public boolean faceDetectEnabled = false;
    private boolean isCaptureRunning = false;
    private boolean isCaptureStarted = false;
    private boolean isFaceDetectionStarted = false;
    private boolean isSurfaceReady = false;
    private String mAntiBandingMode = TtmlNode.TEXT_EMPHASIS_AUTO;
    protected Camera mCamera;
    private HandlerThread mCameraPreviewHandlerThread = null;
    /* access modifiers changed from: private */
    public HandlerThread mCameraRecoverHandlerThread = null;
    private int mCaptureFormat = 17;
    /* access modifiers changed from: private */
    public int mCaptureFps = -1;
    /* access modifiers changed from: private */
    public int mCaptureHeight = -1;
    /* access modifiers changed from: private */
    public ReentrantLock mCaptureLock = new ReentrantLock();
    /* access modifiers changed from: private */
    public int mCaptureWidth = -1;
    private SurfaceTexture mDummySurfaceTexture = null;
    /* access modifiers changed from: private */
    public Handler mHandler = null;
    /* access modifiers changed from: private */
    public boolean mIsAutoFaceFocusEnabled = false;
    private final boolean mIsCameraFacingFront;
    /* access modifiers changed from: private */
    public Object mObjectLock = new Object();
    protected ReentrantLock mPreviewBufferLock = new ReentrantLock();
    private Handler mPreviewHandler = null;
    /* access modifiers changed from: private */
    public Object mRecoverThreadObjectLock = new Object();
    private RectF[] rectArray = null;

    VideoCaptureCamera(Context context, int i10, int i11, EglBase.Context context2, long j10) {
        super(context, i10, i11, context2, j10);
        this.mIsCameraFacingFront = isCameraFacingFront(i10);
    }

    /* access modifiers changed from: private */
    public int allocate_l() {
        try {
            this.mCamera = Camera.open(this.mId);
            Camera.CameraInfo cameraInfo = getCameraInfo(this.mId);
            if (cameraInfo == null) {
                this.mCamera.release();
                this.mCamera = null;
                return -2;
            }
            if (VideoCapture.fetchCapability(this.mId, this.mContext, getCaptureName()) == null) {
                createCapabilities();
            }
            this.mCameraNativeOrientation = cameraInfo.orientation;
            long j10 = this.mNativeVideoCaptureDeviceAndroid;
            if (j10 != 0) {
                this.mIsAutoFaceFocusEnabled = isAutoFaceFocusEnabled(j10);
            }
            this.faceDetectEnabled = isFaceDetectionEnabled(this.mNativeVideoCaptureDeviceAndroid);
            return 0;
        } catch (RuntimeException e10) {
            Logging.e(TAG, "allocate: Camera.open: ", e10);
            return -1;
        }
    }

    private static Rect calculateTapArea(float f10, float f11, float f12) {
        int i10 = (int) ((f10 * 2000.0f) - 1000.0f);
        int i11 = (int) ((f11 * 2000.0f) - 1000.0f);
        int intValue = Float.valueOf(f12 * 300.0f).intValue() / 2;
        RectF rectF = new RectF((float) clamp(i10 - intValue, -1000, 1000), (float) clamp(i11 - intValue, -1000, 1000), (float) clamp(i10 + intValue, -1000, 1000), (float) clamp(i11 + intValue, -1000, 1000));
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private static int clamp(int i10, int i11, int i12) {
        return Math.max(i11, Math.min(i12, i10));
    }

    /* access modifiers changed from: private */
    public void deallocate_l() {
        synchronized (this.mRecoverThreadObjectLock) {
            this.mNativeVideoCaptureDeviceAndroid = 0;
            stopCapture();
            this.mCaptureLock.lock();
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
            this.mCaptureLock.unlock();
            Handler handler = this.mHandler;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
            HandlerThread handlerThread = this.mCameraRecoverHandlerThread;
            if (handlerThread != null) {
                handlerThread.quit();
                this.mCameraRecoverHandlerThread = null;
                this.mHandler = null;
            }
        }
    }

    protected static Camera.CameraInfo getCameraInfo(int i10) {
        if (i10 >= 0 && i10 <= Camera.getNumberOfCameras() - 1) {
            Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
            try {
                Camera.getCameraInfo(i10, cameraInfo);
                return cameraInfo;
            } catch (RuntimeException e10) {
                Logging.e(TAG, "getCameraInfo: Camera.getCameraInfo: ", e10);
            }
        }
        return null;
    }

    static String getCaptureName() {
        return "camera1";
    }

    private int getFrameOrientation() {
        int checkOrientation = checkOrientation();
        if (!this.mIsCameraFacingFront) {
            checkOrientation = 360 - checkOrientation;
        }
        return (getSensorOrientation(this.mId) + checkOrientation) % 360;
    }

    public static int getFrontCameraIndex() {
        try {
            if (Camera.getNumberOfCameras() > 1) {
                return 1;
            }
            return 0;
        } catch (Exception e10) {
            Log.e(TAG, e10.toString());
            return 0;
        }
    }

    /* access modifiers changed from: private */
    public float getMaxZoom_l() {
        if (this.mCamera == null) {
            return -1.0f;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        int i10 = 0;
        if (isZoomSupported(cameraParameters)) {
            i10 = cameraParameters.getMaxZoom();
        }
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null || zoomRatios.size() <= i10) {
            return -1.0f;
        }
        return ((float) zoomRatios.get(i10).intValue()) / 100.0f;
    }

    static String getName(int i10) {
        String str;
        Camera.CameraInfo cameraInfo = getCameraInfo(i10);
        if (cameraInfo == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("camera ");
        sb2.append(i10);
        sb2.append(", facing ");
        if (cameraInfo.facing == 1) {
            str = "front";
        } else {
            str = "back";
        }
        sb2.append(str);
        return sb2.toString();
    }

    static int getNumberOfCameras() {
        int numberOfCameras = Camera.getNumberOfCameras();
        Logging.e(TAG, "camera1 listCount:" + numberOfCameras);
        return numberOfCameras;
    }

    static int getSensorOrientation(int i10) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i10);
        if (cameraInfo == null) {
            return -1;
        }
        return cameraInfo.orientation;
    }

    private List<Integer> getZoomRatios() {
        if (this.mCamera == null) {
            return null;
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (isZoomSupported(cameraParameters)) {
            return cameraParameters.getZoomRatios();
        }
        return null;
    }

    /* access modifiers changed from: private */
    public boolean isAutoFaceFocusSupported_l() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumDetectedFaces() <= 0 || cameraParameters.getMaxNumFocusAreas() <= 0 || !isSupported(TtmlNode.TEXT_EMPHASIS_AUTO, cameraParameters.getSupportedFocusModes())) {
            return false;
        }
        return true;
    }

    static boolean isCameraFacingFront(int i10) {
        Camera.CameraInfo cameraInfo = getCameraInfo(i10);
        if (cameraInfo == null || cameraInfo.facing == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean isExposureSupported_l() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumMeteringAreas() <= 0) {
            return false;
        }
        return true;
    }

    private boolean isFaceDetectedSupported() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumDetectedFaces() <= 0) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean isFocusSupported_l() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null || cameraParameters.getMaxNumFocusAreas() <= 0 || !isSupported(TtmlNode.TEXT_EMPHASIS_AUTO, cameraParameters.getSupportedFocusModes())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: private */
    public boolean isForeground() {
        Context context = this.mContext;
        if (context != null) {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                Logging.e(TAG, "List of RunningAppProcessInfo is null");
                return false;
            }
            for (int i10 = 0; i10 < runningAppProcesses.size(); i10++) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = runningAppProcesses.get(i10);
                if (runningAppProcessInfo == null) {
                    Logging.e(TAG, "ActivityManager.RunningAppProcessInfo is null");
                } else if (runningAppProcessInfo.processName.equals(this.mContext.getPackageName()) && runningAppProcessInfo.importance == 100) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isSupported(String str, List<String> list) {
        return list != null && list.indexOf(str) >= 0;
    }

    /* access modifiers changed from: private */
    public boolean isTorchSupported_l() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return isSupported("torch", cameraParameters.getSupportedFlashModes());
    }

    /* access modifiers changed from: private */
    public boolean isZoomSupported_l() {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return false;
        }
        return cameraParameters.isZoomSupported();
    }

    /* access modifiers changed from: private */
    public void notifyCameraFocusAreaChanged(Rect rect) {
        boolean z10 = true;
        if (this.mId != 1) {
            z10 = false;
        }
        RectF normalizedFaceRect = CoordinatesTransform.normalizedFaceRect(rect, 0, z10);
        float f10 = normalizedFaceRect.left;
        float f11 = normalizedFaceRect.top;
        float width = normalizedFaceRect.width();
        float height = normalizedFaceRect.height();
        Logging.d(TAG, "auto face focus left =" + normalizedFaceRect.left + " top = " + normalizedFaceRect.top + " right = " + normalizedFaceRect.right + " bottom = " + normalizedFaceRect.bottom);
        NotifyCameraFocusAreaChanged(f10, f11, width, height, this.mNativeVideoCaptureDeviceAndroid);
    }

    /* access modifiers changed from: private */
    public void notifyFaceDetection(Camera.Face[] faceArr) {
        this.rectArray = null;
        boolean z10 = true;
        if (this.mId != 1) {
            z10 = false;
        }
        if (faceArr != null && faceArr.length > 0) {
            int length = faceArr.length;
            this.rectArray = new RectF[length];
            this.distanceArray = new int[length];
            for (int i10 = 0; i10 < length; i10++) {
                this.rectArray[i10] = CoordinatesTransform.normalizedFaceRect(faceArr[i10].rect, 0, z10);
                this.distanceArray[i10] = 5;
            }
            NotifyFaceDetection(this.mCaptureWidth, this.mCaptureHeight, this.rectArray, (long) length, this.mNativeVideoCaptureDeviceAndroid);
        }
    }

    private void setAdvancedCameraParameters(Camera.Parameters parameters) {
        if (isSupported("off", parameters.getSupportedFlashModes())) {
            Logging.i(TAG, "AgoraVideo set flash mode = FLASH_MODE_OFF");
            parameters.setFlashMode("off");
        }
        if (isSupported(TtmlNode.TEXT_EMPHASIS_AUTO, parameters.getSupportedWhiteBalance())) {
            Logging.i(TAG, "AgoraVideo set white blance = WHITE_BALANCE_AUTO");
            parameters.setWhiteBalance(TtmlNode.TEXT_EMPHASIS_AUTO);
        }
        if (isSupported("continuous-video", parameters.getSupportedFocusModes())) {
            Logging.i(TAG, "AgoraVideo set Focus mode = FOCUS_MODE_CONTINUOUS_VIDEO");
            parameters.setFocusMode("continuous-video");
        }
        String str = this.mAntiBandingMode;
        if (isSupported(str, parameters.getSupportedAntibanding())) {
            Logging.i(TAG, "AgoraVideo set anti-banding = " + this.mAntiBandingMode);
            parameters.setAntibanding(str);
        }
        if (isSupported(TtmlNode.TEXT_EMPHASIS_AUTO, parameters.getSupportedSceneModes())) {
            Logging.i(TAG, "AgoraVideo set sence mode = " + TtmlNode.TEXT_EMPHASIS_AUTO);
            if (parameters.getSceneMode() != TtmlNode.TEXT_EMPHASIS_AUTO) {
                parameters.setSceneMode(TtmlNode.TEXT_EMPHASIS_AUTO);
            }
        }
    }

    /* access modifiers changed from: private */
    public int setAntiBandingMode_l(int i10) {
        Camera.Parameters parameters;
        this.mAntiBandingMode = toCamera1ABMode(i10);
        Camera camera = this.mCamera;
        if (camera == null || (parameters = camera.getParameters()) == null) {
            return -1;
        }
        String str = this.mAntiBandingMode;
        if (isSupported(str, parameters.getSupportedAntibanding())) {
            Logging.i(TAG, "AgoraVideo set anti-banding = " + str);
            parameters.setAntibanding(str);
            try {
                this.mCamera.setParameters(parameters);
                return 0;
            } catch (Exception e10) {
                Logging.e(TAG, "anti banding got exception:" + e10);
                return 0;
            }
        } else {
            Logging.i(TAG, "not supported anti-banding = " + str);
            return -1;
        }
    }

    private void setDeviceSpecificParameters(Camera.Parameters parameters) {
        String buildDeviceId = DeviceUtils.buildDeviceId();
        String cpuName = DeviceUtils.getCpuName();
        String cpuABI = DeviceUtils.getCpuABI();
        int numberOfCPUCores = DeviceUtils.getNumberOfCPUCores();
        int cPUMaxFreqKHz = DeviceUtils.getCPUMaxFreqKHz();
        Logging.i(TAG, "Current Device: " + buildDeviceId);
        Logging.i(TAG, "CPU name: " + cpuName + ", with " + numberOfCPUCores + " cores, arch: " + cpuABI + ", max Freq: " + cPUMaxFreqKHz);
        if (buildDeviceId.contains("xiaomi/mi note")) {
            Logging.i(TAG, "set MiNote config");
            parameters.set("scene-detect", "on");
            parameters.set("xiaomi-still-beautify-values", "i:3");
            parameters.set("skinToneEnhancement", "enable");
            parameters.set("auto-exposure", "center-weighted");
        }
        if (buildDeviceId.contains("oppo/r7c/r7c")) {
            Logging.i(TAG, "set oppo r7c config");
            parameters.set("skinToneEnhancement", 1);
            parameters.set("face-beautify", 100);
            parameters.set("auto-exposure", "center-weighted");
        }
    }

    /* access modifiers changed from: private */
    public void setExposureCompensation_l(int i10) {
        Camera.Parameters parameters;
        Logging.i(TAG, "setExposureCompensation:" + i10);
        Camera camera = this.mCamera;
        if (camera != null && (parameters = camera.getParameters()) != null) {
            float exposureCompensationStep = parameters.getExposureCompensationStep();
            int minExposureCompensation = parameters.getMinExposureCompensation();
            int maxExposureCompensation = parameters.getMaxExposureCompensation();
            int exposureCompensation = parameters.getExposureCompensation();
            Logging.i(TAG, "compensation step=" + exposureCompensationStep + ", min=" + minExposureCompensation + ", max=" + maxExposureCompensation + ", cur index=" + exposureCompensation);
            if (i10 > maxExposureCompensation) {
                i10 = maxExposureCompensation;
            }
            if (i10 >= minExposureCompensation) {
                minExposureCompensation = i10;
            }
            parameters.setExposureCompensation(minExposureCompensation);
            try {
                this.mCamera.setParameters(parameters);
            } catch (Exception e10) {
                Logging.e(TAG, "exposure compensation got exception:" + e10);
            }
            int exposureCompensation2 = parameters.getExposureCompensation();
            Logging.i(TAG, "cur index=" + exposureCompensation2 + ", ev=" + (exposureCompensationStep * ((float) exposureCompensation2)));
        }
    }

    /* access modifiers changed from: private */
    public int setExposure_l(float f10, float f11, boolean z10) {
        Logging.d(TAG, "setExposure called camera api1 x = " + f10 + " y = " + f11);
        if (this.mCamera == null) {
            return -1;
        }
        if (f10 < 0.0f || f10 > 1.0f || f11 < 0.0f || f11 > 1.0f) {
            Logging.e(TAG, "set exposure unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f10, f11, 1.5f);
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters = getCameraParameters();
            if (cameraParameters == null) {
                return -1;
            }
            if (cameraParameters.getMaxNumMeteringAreas() > 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Camera.Area(calculateTapArea, LogSeverity.EMERGENCY_VALUE));
                cameraParameters.setMeteringAreas(arrayList);
            } else {
                Logging.i(TAG, "metering areas not supported");
            }
            try {
                this.mCamera.setParameters(cameraParameters);
                this.mCamera.startPreview();
            } catch (Exception e10) {
                Logging.e(TAG, "setExposure failed, " + e10);
                return -1;
            }
        }
        long j10 = this.mNativeVideoCaptureDeviceAndroid;
        if (j10 == 0) {
            return 0;
        }
        NotifyCameraExposureAreaChanged(f10, f11, 0.0f, 0.0f, j10);
        return 0;
    }

    /* access modifiers changed from: private */
    public int setFocus_l(float f10, float f11, boolean z10) {
        Logging.d(TAG, "setFocus called camera api1");
        if (this.mCamera == null) {
            return -1;
        }
        if (f10 < 0.0f || f10 > 1.0f || f11 < 0.0f || f11 > 1.0f) {
            Logging.e(TAG, "set focus unreasonable inputs");
            return -1;
        }
        Rect calculateTapArea = calculateTapArea(f10, f11, 1.0f);
        Rect calculateTapArea2 = calculateTapArea(f10, f11, 1.5f);
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e10) {
            Logging.w(TAG, "Failed to cancle AutoFocus" + e10);
        }
        Camera.Parameters cameraParameters = getCameraParameters();
        if (cameraParameters == null) {
            return -1;
        }
        if (cameraParameters.getMaxNumFocusAreas() > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Camera.Area(calculateTapArea, LogSeverity.EMERGENCY_VALUE));
            cameraParameters.setFocusAreas(arrayList);
        } else {
            Logging.i(TAG, "focus areas not supported");
        }
        if (cameraParameters.getMaxNumMeteringAreas() > 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Camera.Area(calculateTapArea2, LogSeverity.EMERGENCY_VALUE));
            cameraParameters.setMeteringAreas(arrayList2);
        } else {
            Logging.i(TAG, "metering areas not supported");
        }
        final String focusMode = cameraParameters.getFocusMode();
        if (isSupported("macro", cameraParameters.getSupportedFocusModes())) {
            cameraParameters.setFocusMode("macro");
            synchronized (this.mObjectLock) {
                this.mCamera.setParameters(cameraParameters);
            }
        } else {
            Logging.i("focus", "FOCUS_MODE_MACRO is not supported");
        }
        try {
            this.mCamera.autoFocus(new Camera.AutoFocusCallback() {
                public void onAutoFocus(boolean z10, Camera camera) {
                    if (VideoCaptureCamera.this.mCamera != null) {
                        Camera.Parameters parameters = camera.getParameters();
                        parameters.setFocusMode(focusMode);
                        synchronized (VideoCaptureCamera.this.mObjectLock) {
                            camera.setParameters(parameters);
                        }
                    }
                }
            });
            long j10 = this.mNativeVideoCaptureDeviceAndroid;
            if (j10 == 0) {
                return 0;
            }
            NotifyCameraFocusAreaChanged(f10, f11, 0.0f, 0.0f, j10);
            return 0;
        } catch (Exception e11) {
            Logging.w(TAG, "mCamera.autoFocus Exception: " + e11);
            return -1;
        }
    }

    /* access modifiers changed from: private */
    public int setTorchMode_l(boolean z10) {
        Camera.Parameters cameraParameters;
        if (this.mCamera == null || (cameraParameters = getCameraParameters()) == null) {
            return -2;
        }
        List<String> supportedFlashModes = cameraParameters.getSupportedFlashModes();
        if (supportedFlashModes == null || !supportedFlashModes.contains("torch")) {
            return -1;
        }
        if (z10) {
            cameraParameters.setFlashMode("torch");
        } else {
            cameraParameters.setFlashMode("off");
        }
        this.mCamera.setParameters(cameraParameters);
        return 0;
    }

    /* access modifiers changed from: private */
    public int setZoom_l(float f10) {
        if (f10 < 0.0f) {
            return -1;
        }
        int i10 = (int) ((f10 * 100.0f) + 0.5f);
        List<Integer> zoomRatios = getZoomRatios();
        if (zoomRatios == null) {
            return -1;
        }
        int i11 = 0;
        while (true) {
            if (i11 >= zoomRatios.size()) {
                i11 = 0;
                break;
            } else if (i10 <= zoomRatios.get(i11).intValue()) {
                break;
            } else {
                i11++;
            }
        }
        if (this.mCamera != null) {
            Camera.Parameters cameraParameters = getCameraParameters();
            if (isZoomSupported(cameraParameters)) {
                if (i11 > cameraParameters.getMaxZoom()) {
                    Logging.w(TAG, "zoom value is larger than maxZoom value");
                    return -1;
                }
                cameraParameters.setZoom(i11);
                try {
                    this.mCamera.setParameters(cameraParameters);
                } catch (Exception e10) {
                    Logging.w(TAG, "setParameters failed, zoomLevel: " + i11 + ", " + e10);
                }
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ca A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int startCapture_l(int r10, int r11, int r12) {
        /*
            r9 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "startCapture, w="
            r0.append(r1)
            r0.append(r10)
            java.lang.String r1 = ", h="
            r0.append(r1)
            r0.append(r11)
            java.lang.String r1 = ", fps="
            r0.append(r1)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "CAMERA1"
            io.agora.rtc.internal.Logging.i(r1, r0)
            android.hardware.Camera r0 = r9.mCamera
            r2 = -1
            if (r0 != 0) goto L_0x0031
            java.lang.String r10 = "startCapture: camera is null!!"
            io.agora.rtc.internal.Logging.e(r1, r10)
            return r2
        L_0x0031:
            int r0 = r9.mCaptureOutputDataType
            r3 = 0
            r4 = 2
            r5 = 1
            r6 = 0
            if (r0 == r5) goto L_0x003b
            if (r0 != r4) goto L_0x0061
        L_0x003b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r7 = "Camera1Tex-"
            r0.append(r7)
            int r7 = r9.mId
            r0.append(r7)
            java.lang.String r0 = r0.toString()
            io.agora.rtc.gl.EglBase$Context r7 = r9.mShareContext
            r8 = 8
            io.agora.rtc.gl.SurfaceTextureHelper r0 = io.agora.rtc.gl.SurfaceTextureHelper.create(r0, r7, r8)
            r9.mSurfaceTextureHelper = r0
            if (r0 != 0) goto L_0x0063
            java.lang.String r0 = "Failed to create SurfaceTextureHelper, force fallback to raw data type"
            io.agora.rtc.internal.Logging.e(r1, r0)
            r9.mCaptureOutputDataType = r3
        L_0x0061:
            r0 = r6
            goto L_0x008c
        L_0x0063:
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            r0.setDefaultBufferSize(r10, r11)
            io.agora.rtc.gl.SurfaceTextureHelper r0 = r9.mSurfaceTextureHelper
            r0.startListening(r9)
            io.agora.rtc.gl.SurfaceTextureHelper r0 = r9.mSurfaceTextureHelper
            io.agora.rtc.gl.EglBase$Context r0 = r0.getEglContext()
            r9.mEglContext = r0
            io.agora.rtc.gl.SurfaceTextureHelper r0 = r9.mSurfaceTextureHelper
            android.graphics.SurfaceTexture r0 = r0.getSurfaceTexture()
            int r7 = r9.mCaptureOutputDataType
            if (r7 != r4) goto L_0x008c
            io.agora.rtc.video.VideoCapture$TextureAndRawBufferSynchronizer r4 = r9.mTextureAndRawBufferSynchronizer
            if (r4 != 0) goto L_0x008c
            io.agora.rtc.video.VideoCapture$TextureAndRawBufferSynchronizer r4 = new io.agora.rtc.video.VideoCapture$TextureAndRawBufferSynchronizer
            r4.<init>()
            r9.mTextureAndRawBufferSynchronizer = r4
        L_0x008c:
            int r4 = r9.mCaptureOutputDataType
            if (r4 != 0) goto L_0x00a5
            android.graphics.SurfaceTexture r0 = r9.mDummySurfaceTexture
            if (r0 != 0) goto L_0x00a3
            android.graphics.SurfaceTexture r0 = new android.graphics.SurfaceTexture     // Catch:{ OutOfResourcesException -> 0x009e }
            r4 = 42
            r0.<init>(r4)     // Catch:{ OutOfResourcesException -> 0x009e }
            r9.mDummySurfaceTexture = r0     // Catch:{ OutOfResourcesException -> 0x009e }
            goto L_0x00a3
        L_0x009e:
            java.lang.String r0 = "failed to create dummy SurfaceTexture!"
            io.agora.rtc.internal.Logging.e(r1, r0)
        L_0x00a3:
            android.graphics.SurfaceTexture r0 = r9.mDummySurfaceTexture
        L_0x00a5:
            if (r0 != 0) goto L_0x00a9
        L_0x00a7:
            r3 = -1
            goto L_0x00c8
        L_0x00a9:
            java.util.concurrent.locks.ReentrantLock r4 = r9.mCaptureLock
            r4.lock()
            android.hardware.Camera r4 = r9.mCamera     // Catch:{ Exception -> 0x00bb }
            r4.setPreviewTexture(r0)     // Catch:{ Exception -> 0x00bb }
            java.util.concurrent.locks.ReentrantLock r0 = r9.mCaptureLock
            r0.unlock()
            goto L_0x00c8
        L_0x00b9:
            r10 = move-exception
            goto L_0x0100
        L_0x00bb:
            java.lang.String r0 = "failed to set preview texture, invalid surfaceTexture!"
            io.agora.rtc.internal.Logging.e(r1, r0)     // Catch:{ all -> 0x00b9 }
            r9.mDummySurfaceTexture = r6     // Catch:{ all -> 0x00b9 }
            java.util.concurrent.locks.ReentrantLock r0 = r9.mCaptureLock
            r0.unlock()
            goto L_0x00a7
        L_0x00c8:
            if (r3 == 0) goto L_0x00cb
            return r3
        L_0x00cb:
            java.util.concurrent.locks.ReentrantLock r0 = r9.mCaptureLock
            r0.lock()
            r9.isCaptureStarted = r5
            r9.mCaptureWidth = r10
            r9.mCaptureHeight = r11
            r9.mCaptureFps = r12
            int r2 = r9.tryStartCapture(r10, r11, r12)     // Catch:{ all -> 0x00e2 }
        L_0x00dc:
            java.util.concurrent.locks.ReentrantLock r10 = r9.mCaptureLock
            r10.unlock()
            goto L_0x00f8
        L_0x00e2:
            r10 = move-exception
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f9 }
            r11.<init>()     // Catch:{ all -> 0x00f9 }
            java.lang.String r12 = "try start capture failed "
            r11.append(r12)     // Catch:{ all -> 0x00f9 }
            r11.append(r10)     // Catch:{ all -> 0x00f9 }
            java.lang.String r10 = r11.toString()     // Catch:{ all -> 0x00f9 }
            io.agora.rtc.internal.Logging.e(r1, r10)     // Catch:{ all -> 0x00f9 }
            goto L_0x00dc
        L_0x00f8:
            return r2
        L_0x00f9:
            r10 = move-exception
            java.util.concurrent.locks.ReentrantLock r11 = r9.mCaptureLock
            r11.unlock()
            throw r10
        L_0x0100:
            java.util.concurrent.locks.ReentrantLock r11 = r9.mCaptureLock
            r11.unlock()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.startCapture_l(int, int, int):int");
    }

    private void startFaceDetection() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, (Runnable) new Runnable() {
                public void run() {
                    VideoCaptureCamera.this.startFaceDetection_l();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void startFaceDetection_l() {
        if (this.mCamera != null) {
            try {
                Logging.i(TAG, "enable face detection");
                this.mCamera.startFaceDetection();
                this.isFaceDetectionStarted = true;
            } catch (Exception e10) {
                Logging.e(TAG, "start face detection failed:" + e10);
                this.mCamera.stopFaceDetection();
                this.isFaceDetectionStarted = false;
            }
        }
    }

    /* access modifiers changed from: private */
    public int stopCapture_l() {
        int i10;
        if (!this.isCaptureStarted) {
            Logging.w(TAG, "already stop capture");
            return 0;
        }
        try {
            if (this.isFaceDetectionStarted) {
                stopFaceDetection();
                this.mCamera.setFaceDetectionListener((Camera.FaceDetectionListener) null);
            }
        } catch (RuntimeException e10) {
            Logging.e(TAG, "Failed to stop face detection", e10);
        }
        try {
            this.mCamera.cancelAutoFocus();
        } catch (RuntimeException e11) {
            Logging.e(TAG, "Failed to cancle AutoFocus", e11);
        }
        try {
            this.mPreviewBufferLock.lock();
            this.isCaptureRunning = false;
            this.mCamera.stopPreview();
            this.mCamera.setErrorCallback((Camera.ErrorCallback) null);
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
            }
            this.mEglContext = null;
            int i11 = this.mCaptureOutputDataType;
            if (i11 == 0 || i11 == 2) {
                this.mCamera.setPreviewCallbackWithBuffer((Camera.PreviewCallback) null);
            }
            i10 = 0;
        } catch (RuntimeException e12) {
            Logging.e(TAG, "Failed to stop camera", e12);
            i10 = -1;
        }
        this.mPreviewBufferLock.unlock();
        if (i10 == 0) {
            this.isCaptureStarted = false;
        }
        return i10;
    }

    private void stopFaceDetection() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, (Runnable) new Runnable() {
                public void run() {
                    VideoCaptureCamera.this.stopFaceDetection_l();
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void stopFaceDetection_l() {
        if (this.mCamera != null) {
            Logging.i(TAG, "disable face detection");
            this.mCamera.stopFaceDetection();
            this.isFaceDetectionStarted = false;
        }
    }

    private String toCamera1ABMode(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? TtmlNode.TEXT_EMPHASIS_AUTO : "60hz" : "50hz" : "off";
    }

    private int tryStartCapture(int i10, int i11, int i12) {
        int i13;
        if (this.mCamera == null) {
            Logging.e(TAG, "Camera not initialized %d" + this.mId);
            return -1;
        }
        Logging.i(TAG, "tryStartCapture: " + i10 + StyleConstants.SpecialSymbols.WILD_CARD + i11 + ", frameRate: " + i12 + ", isCaptureRunning: " + this.isCaptureRunning + ", isSurfaceReady: " + this.isSurfaceReady + ", isCaptureStarted: " + this.isCaptureStarted + ", outputDataType: " + this.mCaptureOutputDataType);
        if (this.isCaptureRunning || !this.isCaptureStarted) {
            Logging.w(TAG, "tryStartCapture return");
            return 0;
        }
        Camera.Parameters parameters = this.mCamera.getParameters();
        parameters.setPreviewSize(i10, i11);
        parameters.setPreviewFormat(this.mCaptureFormat);
        if (this.mPQFirst < 1) {
            Logging.i(TAG, "camera1::fps first");
            List<int[]> supportedPreviewFpsRange = parameters.getSupportedPreviewFpsRange();
            if (supportedPreviewFpsRange.size() <= 0) {
                parameters.setPreviewFrameRate(i12);
            } else {
                int i14 = 0;
                while (true) {
                    if (i14 >= supportedPreviewFpsRange.size()) {
                        break;
                    } else if (supportedPreviewFpsRange.get(i14)[0] >= i12 * 1000) {
                        parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i14)[0], supportedPreviewFpsRange.get(i14)[1]);
                        break;
                    } else {
                        i14++;
                    }
                }
                if (i14 == supportedPreviewFpsRange.size()) {
                    int i15 = i14 - 1;
                    parameters.setPreviewFpsRange(supportedPreviewFpsRange.get(i15)[0], supportedPreviewFpsRange.get(i15)[1]);
                }
            }
        } else {
            Logging.i(TAG, "camera1::PQ first");
            parameters.setPreviewFrameRate(i12);
        }
        setAdvancedCameraParameters(parameters);
        setDeviceSpecificParameters(parameters);
        this.mCamera.setParameters(parameters);
        int i16 = this.mCaptureOutputDataType;
        if (i16 == 0 || i16 == 2) {
            i13 = (((i10 * i11) * ImageFormat.getBitsPerPixel(this.mCaptureFormat)) / 8) + 4096;
            for (int i17 = 0; i17 < 3; i17++) {
                this.mCamera.addCallbackBuffer(new byte[i13]);
            }
            this.mCamera.setPreviewCallbackWithBuffer(this);
        } else {
            i13 = 0;
        }
        this.mCamera.setErrorCallback(new Camera.ErrorCallback() {
            public void onError(int i10, Camera camera) {
                Logging.e(VideoCaptureCamera.TAG, "onError: error code" + i10);
                if (i10 == 2 || i10 == 100 || i10 == 1) {
                    VideoCaptureCamera videoCaptureCamera = VideoCaptureCamera.this;
                    if (videoCaptureCamera.mCamera != null) {
                        videoCaptureCamera.stopCapture();
                        VideoCaptureCamera.this.mCaptureLock.lock();
                        try {
                            Camera camera2 = VideoCaptureCamera.this.mCamera;
                            if (camera2 != null) {
                                camera2.release();
                                VideoCaptureCamera.this.mCamera = null;
                            }
                        } catch (Exception e10) {
                            Logging.e(VideoCaptureCamera.TAG, "Camera release failed, " + e10);
                        } catch (Throwable th2) {
                            VideoCaptureCamera.this.mCaptureLock.unlock();
                            throw th2;
                        }
                        VideoCaptureCamera.this.mCaptureLock.unlock();
                    }
                    synchronized (VideoCaptureCamera.this.mRecoverThreadObjectLock) {
                        if (VideoCaptureCamera.this.mCameraRecoverHandlerThread == null) {
                            HandlerThread unused = VideoCaptureCamera.this.mCameraRecoverHandlerThread = new HandlerThread("camera-recover-thread");
                            VideoCaptureCamera.this.mCameraRecoverHandlerThread.start();
                            if (VideoCaptureCamera.this.mCameraRecoverHandlerThread != null) {
                                Handler unused2 = VideoCaptureCamera.this.mHandler = new Handler(VideoCaptureCamera.this.mCameraRecoverHandlerThread.getLooper());
                            }
                        }
                        if (VideoCaptureCamera.this.mHandler != null) {
                            VideoCaptureCamera.this.mHandler.postDelayed(new Runnable() {
                                /* JADX WARNING: Code restructure failed: missing block: B:17:0x0077, code lost:
                                    return;
                                 */
                                /* Code decompiled incorrectly, please refer to instructions dump. */
                                public void run() {
                                    /*
                                        r7 = this;
                                        io.agora.rtc.video.VideoCaptureCamera$2 r0 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this
                                        io.agora.rtc.video.VideoCaptureCamera r0 = io.agora.rtc.video.VideoCaptureCamera.this
                                        java.lang.Object r0 = r0.mRecoverThreadObjectLock
                                        monitor-enter(r0)
                                        java.lang.String r1 = "CAMERA1"
                                        java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0078 }
                                        r2.<init>()     // Catch:{ all -> 0x0078 }
                                        java.lang.String r3 = "native handle = "
                                        r2.append(r3)     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera$2 r3 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r3 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        long r3 = r3.mNativeVideoCaptureDeviceAndroid     // Catch:{ all -> 0x0078 }
                                        r2.append(r3)     // Catch:{ all -> 0x0078 }
                                        java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.internal.Logging.i(r1, r2)     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera$2 r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r1 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        boolean r1 = r1.isForeground()     // Catch:{ all -> 0x0078 }
                                        if (r1 == 0) goto L_0x005f
                                        io.agora.rtc.video.VideoCaptureCamera$2 r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r1 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        android.hardware.Camera r2 = r1.mCamera     // Catch:{ all -> 0x0078 }
                                        if (r2 != 0) goto L_0x005f
                                        long r2 = r1.mNativeVideoCaptureDeviceAndroid     // Catch:{ all -> 0x0078 }
                                        r4 = 0
                                        int r6 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                                        if (r6 == 0) goto L_0x005f
                                        r1.allocate()     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera$2 r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r1 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        int r2 = r1.mCaptureWidth     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera$2 r3 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r3 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        int r3 = r3.mCaptureHeight     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera$2 r4 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r4 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        int r4 = r4.mCaptureFps     // Catch:{ all -> 0x0078 }
                                        r1.startCapture(r2, r3, r4)     // Catch:{ all -> 0x0078 }
                                        monitor-exit(r0)     // Catch:{ all -> 0x0078 }
                                        return
                                    L_0x005f:
                                        io.agora.rtc.video.VideoCaptureCamera$2 r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r1 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        android.os.Handler r1 = r1.mHandler     // Catch:{ all -> 0x0078 }
                                        if (r1 == 0) goto L_0x0076
                                        io.agora.rtc.video.VideoCaptureCamera$2 r1 = io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.this     // Catch:{ all -> 0x0078 }
                                        io.agora.rtc.video.VideoCaptureCamera r1 = io.agora.rtc.video.VideoCaptureCamera.this     // Catch:{ all -> 0x0078 }
                                        android.os.Handler r1 = r1.mHandler     // Catch:{ all -> 0x0078 }
                                        r2 = 2000(0x7d0, double:9.88E-321)
                                        r1.postDelayed(r7, r2)     // Catch:{ all -> 0x0078 }
                                    L_0x0076:
                                        monitor-exit(r0)     // Catch:{ all -> 0x0078 }
                                        return
                                    L_0x0078:
                                        r1 = move-exception
                                        monitor-exit(r0)     // Catch:{ all -> 0x0078 }
                                        throw r1
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: io.agora.rtc.video.VideoCaptureCamera.AnonymousClass2.AnonymousClass1.run():void");
                                }
                            }, 2000);
                        }
                    }
                }
            }
        });
        this.mCamera.startPreview();
        if (isAutoFaceFocusSupported()) {
            this.mCamera.setFaceDetectionListener(new Camera.FaceDetectionListener() {
                private long mLastFocusedTs;

                public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                    if (VideoCaptureCamera.this.faceDetectEnabled) {
                        VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                    }
                    if (faceArr != null && faceArr.length != 0 && camera != null && VideoCaptureCamera.this.mIsAutoFaceFocusEnabled) {
                        if (System.currentTimeMillis() - this.mLastFocusedTs < C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                            Camera.Face face = faceArr[0];
                            if (face.score > 20) {
                                VideoCaptureCamera.this.notifyCameraFocusAreaChanged(face.rect);
                            }
                        } else if (faceArr[0].score <= 50) {
                            Logging.i(VideoCaptureCamera.TAG, "face score = " + faceArr[0].score);
                        } else {
                            try {
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(new Camera.Area(faceArr[0].rect, 1000));
                                if (camera.getParameters().getMaxNumFocusAreas() > 0) {
                                    camera.getParameters().setFocusAreas(arrayList);
                                }
                                if (camera.getParameters().getMaxNumMeteringAreas() > 0) {
                                    camera.getParameters().setMeteringAreas(arrayList);
                                }
                                VideoCaptureCamera.this.notifyCameraFocusAreaChanged(faceArr[0].rect);
                                camera.autoFocus(new Camera.AutoFocusCallback() {
                                    public void onAutoFocus(boolean z10, Camera camera) {
                                        Logging.d(VideoCaptureCamera.TAG, "auto face focus called api1 every 3 seconds");
                                        if (camera != null) {
                                            try {
                                                camera.cancelAutoFocus();
                                            } catch (RuntimeException e10) {
                                                Logging.w(VideoCaptureCamera.TAG, "Exception in cancelAutoFocus: " + Log.getStackTraceString(e10));
                                            }
                                        }
                                    }
                                });
                                this.mLastFocusedTs = System.currentTimeMillis();
                            } catch (RuntimeException e10) {
                                Logging.w(VideoCaptureCamera.TAG, "Exception in onFaceDetection callback: " + Log.getStackTraceString(e10));
                            }
                        }
                    }
                }
            });
            if (this.mIsAutoFaceFocusEnabled || this.faceDetectEnabled) {
                startFaceDetection();
            }
        } else if (isFaceDetectedSupported()) {
            this.mCamera.setFaceDetectionListener(new Camera.FaceDetectionListener() {
                public void onFaceDetection(Camera.Face[] faceArr, Camera camera) {
                    if (VideoCaptureCamera.this.faceDetectEnabled) {
                        VideoCaptureCamera.this.notifyFaceDetection(faceArr);
                    }
                }
            });
            if (this.faceDetectEnabled) {
                startFaceDetection();
            }
        }
        this.mPreviewBufferLock.lock();
        this.mExpectedRawBufferSize = i13;
        this.isCaptureRunning = true;
        this.mPreviewBufferLock.unlock();
        Camera.Parameters parameters2 = this.mCamera.getParameters();
        Logging.i(TAG, "Params: " + parameters2.flatten());
        return 0;
    }

    public int UnRegisterNativeHandle() {
        Logging.d(TAG, "UnRegisterNativeHandle called");
        synchronized (this.mRecoverThreadObjectLock) {
            this.mNativeVideoCaptureDeviceAndroid = 0;
        }
        return 0;
    }

    public int allocate() {
        if (this.mCameraPreviewHandlerThread == null) {
            HandlerThread handlerThread = new HandlerThread("camera-preview-thread");
            this.mCameraPreviewHandlerThread = handlerThread;
            handlerThread.start();
            if (this.mCameraPreviewHandlerThread != null) {
                this.mPreviewHandler = new Handler(this.mCameraPreviewHandlerThread.getLooper());
            }
        }
        Handler handler = this.mPreviewHandler;
        if (handler == null) {
            return 0;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(handler, (Runnable) new Runnable() {
            public void run() {
                int unused = VideoCaptureCamera.this.allocate_l();
            }
        });
        return 0;
    }

    public int createCapabilities() {
        String str;
        Camera.Parameters cameraParameters = getCameraParameters();
        if (cameraParameters != null) {
            String str2 = "\"id\":" + this.mId + ",";
            List<Camera.Size> supportedPreviewSizes = cameraParameters.getSupportedPreviewSizes();
            String str3 = "";
            String str4 = str3;
            for (int i10 = 0; i10 < supportedPreviewSizes.size(); i10++) {
                int i11 = supportedPreviewSizes.get(i10).width;
                int i12 = supportedPreviewSizes.get(i10).height;
                if (i11 >= 240 && i12 >= 240 && (i11 >= 320 || i12 >= 320)) {
                    String str5 = "{\"w\":" + i11 + ",\"h\":" + i12 + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
                    if (!str4.isEmpty()) {
                        str4 = str4 + "," + str5;
                    } else {
                        str4 = str5;
                    }
                }
            }
            List<Integer> supportedPreviewFormats = cameraParameters.getSupportedPreviewFormats();
            if (VideoCapture.isEmulator()) {
                supportedPreviewFormats.remove(842094169);
            }
            String str6 = str3;
            for (int i13 = 0; i13 < supportedPreviewFormats.size(); i13++) {
                int translateToEngineFormat = VideoCapture.translateToEngineFormat(supportedPreviewFormats.get(i13).intValue());
                if (i13 != supportedPreviewFormats.size() - 1) {
                    str6 = str6 + translateToEngineFormat + ",";
                } else {
                    str6 = str6 + translateToEngineFormat;
                }
            }
            List<Integer> supportedPreviewFrameRates = cameraParameters.getSupportedPreviewFrameRates();
            for (int i14 = 0; i14 < supportedPreviewFrameRates.size(); i14++) {
                int intValue = supportedPreviewFrameRates.get(i14).intValue();
                if (i14 != supportedPreviewFrameRates.size() - 1) {
                    str3 = str3 + intValue + ",";
                } else {
                    str3 = str3 + intValue;
                }
            }
            str = StyleConstants.SpecialSymbols.PLACEHOLDER_START + str2 + "\"resolution\":" + "[" + str4 + "]," + "\"format\":" + "[" + str6 + "]," + "\"fps\":" + "[" + str3 + "]}";
        } else {
            str = null;
        }
        VideoCapture.cacheCapability(this.mId, this.mContext, str, getCaptureName());
        return 0;
    }

    public void deallocate() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, (Runnable) new Runnable() {
                public void run() {
                    VideoCaptureCamera.this.deallocate_l();
                }
            });
        }
        Handler handler2 = this.mPreviewHandler;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages((Object) null);
        }
        HandlerThread handlerThread = this.mCameraPreviewHandlerThread;
        if (handlerThread != null) {
            handlerThread.quit();
            this.mCameraPreviewHandlerThread = null;
            this.mPreviewHandler = null;
        }
    }

    public Camera.Parameters getCameraParameters() {
        try {
            return this.mCamera.getParameters();
        } catch (RuntimeException e10) {
            Logging.e(TAG, "getCameraParameters: Camera.getParameters: ", e10);
            Camera camera = this.mCamera;
            if (camera != null) {
                camera.release();
                this.mCamera = null;
            }
            return null;
        }
    }

    public float getMaxZoom() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Float) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Float>() {
                public Float call() {
                    return Float.valueOf(VideoCaptureCamera.this.getMaxZoom_l());
                }
            })).floatValue();
        }
        return -1.0f;
    }

    public boolean isAutoFaceFocusSupported() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Boolean>() {
                public Boolean call() {
                    return Boolean.valueOf(VideoCaptureCamera.this.isAutoFaceFocusSupported_l());
                }
            })).booleanValue();
        }
        return false;
    }

    public boolean isExposureSupported() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Boolean>() {
                public Boolean call() {
                    return Boolean.valueOf(VideoCaptureCamera.this.isExposureSupported_l());
                }
            })).booleanValue();
        }
        return false;
    }

    public boolean isFocusSupported() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Boolean>() {
                public Boolean call() {
                    return Boolean.valueOf(VideoCaptureCamera.this.isFocusSupported_l());
                }
            })).booleanValue();
        }
        return false;
    }

    public boolean isTorchSupported() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Boolean>() {
                public Boolean call() {
                    return Boolean.valueOf(VideoCaptureCamera.this.isTorchSupported_l());
                }
            })).booleanValue();
        }
        return false;
    }

    public boolean isZoomSupported() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Boolean>() {
                public Boolean call() {
                    return Boolean.valueOf(VideoCaptureCamera.this.isZoomSupported_l());
                }
            })).booleanValue();
        }
        return false;
    }

    public void onPreviewFrame(byte[] bArr, Camera camera) {
        try {
            this.mPreviewBufferLock.lock();
            if (bArr != null) {
                if (this.isCaptureRunning) {
                    int length = bArr.length;
                    int i10 = this.mExpectedRawBufferSize;
                    if (length == i10 && this.mNativeVideoCaptureDeviceAndroid != 0) {
                        onRawBufferAvailable(bArr, i10);
                    } else if (this.mNativeVideoCaptureDeviceAndroid == 0) {
                        Logging.w(TAG, "warning mNativeVideoCaptureDeviceAndroid = 0, error");
                    }
                    if (camera != null && this.isCaptureRunning) {
                        camera.addCallbackBuffer(bArr);
                    }
                    this.mPreviewBufferLock.unlock();
                }
            }
        } finally {
            if (camera != null && this.isCaptureRunning) {
                camera.addCallbackBuffer(bArr);
            }
            this.mPreviewBufferLock.unlock();
        }
    }

    public void onTextureFrameAvailable(int i10, float[] fArr, long j10) {
        int frameOrientation = getFrameOrientation();
        if (this.mIsCameraFacingFront) {
            fArr = RendererCommon.multiplyMatrices(fArr, RendererCommon.horizontalFlipMatrix());
        }
        VideoFrame.TextureBuffer createTextureBuffer = this.mSurfaceTextureHelper.createTextureBuffer(this.mCaptureWidth, this.mCaptureHeight, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr));
        onTextureBufferAvailable(createTextureBuffer, frameOrientation, j10);
        createTextureBuffer.release();
    }

    public int setAntiBandingMode(final int i10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.setAntiBandingMode_l(i10));
                }
            })).intValue();
        }
        return -1;
    }

    public int setAutoFaceFocus(boolean z10) {
        boolean z11;
        Logging.d(TAG, "setAutoFaceFocus: " + z10);
        if (this.mIsAutoFaceFocusEnabled != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.mIsAutoFaceFocusEnabled = z10;
        if (isAutoFaceFocusSupported() && z11) {
            boolean z12 = this.mIsAutoFaceFocusEnabled;
            if (z12 && !this.isFaceDetectionStarted) {
                startFaceDetection();
            } else if (!z12 && this.isFaceDetectionStarted && !this.faceDetectEnabled) {
                stopFaceDetection();
            }
        }
        return 0;
    }

    public int setCaptureFormat(int i10, int i11, boolean z10) {
        Logging.i(TAG, "setCaptureFormat: " + i10 + " type: " + i11 + " force texture oes: " + z10);
        VideoCapture.FORCE_TEXTURE_OES = z10;
        this.mCaptureOutputDataType = VideoCapture.translateToCaptureOutputDataType(i11);
        int translateToAndroidFormat = VideoCapture.translateToAndroidFormat(i10);
        this.mCaptureFormat = translateToAndroidFormat;
        if (translateToAndroidFormat != 0) {
            return 0;
        }
        Logging.e(TAG, "setCaptureFormat failed, unkonwn format: " + i10);
        return -1;
    }

    public int setEdgeEnhanceMode(int i10) {
        Logging.e(TAG, "EdgeEnhancement not supported in camera1 ");
        return -1;
    }

    public int setExposure(final float f10, final float f11, final boolean z10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.setExposure_l(f10, f11, z10));
                }
            })).intValue();
        }
        return -1;
    }

    public int setExposureCompensation(final int i10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    VideoCaptureCamera.this.setExposureCompensation_l(i10);
                    return 0;
                }
            })).intValue();
        }
        return -1;
    }

    public int setFaceDetection(boolean z10) {
        boolean z11;
        Logging.d(TAG, "setFaceDetection: " + z10);
        if (this.faceDetectEnabled != z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.faceDetectEnabled = z10;
        if (isFaceDetectedSupported() && z11) {
            boolean z12 = this.faceDetectEnabled;
            if (z12 && !this.isFaceDetectionStarted) {
                startFaceDetection();
            } else if (!z12 && this.isFaceDetectionStarted && !this.mIsAutoFaceFocusEnabled) {
                stopFaceDetection();
            }
        }
        return 0;
    }

    public int setFocus(final float f10, final float f11, final boolean z10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.setFocus_l(f10, f11, z10));
                }
            })).intValue();
        }
        return -1;
    }

    public int setNoiseReductionMode(int i10) {
        Logging.e(TAG, "NoiseReduction not supported in camera1 ");
        return -1;
    }

    public int setTorchMode(final boolean z10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.setTorchMode_l(z10));
                }
            })).intValue();
        }
        return -1;
    }

    public int setVideoStabilityMode(int i10) {
        Logging.e(TAG, "VideoStability not supported in camera1 ");
        return -1;
    }

    public int setZoom(final float f10) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.setZoom_l(f10));
                }
            })).intValue();
        }
        return -1;
    }

    public int startCapture(final int i10, final int i11, final int i12) {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.startCapture_l(i10, i11, i12));
                }
            })).intValue();
        }
        return -1;
    }

    public int stopCapture() {
        Handler handler = this.mPreviewHandler;
        if (handler != null) {
            return ((Integer) ThreadUtils.invokeAtFrontUninterruptibly(handler, new Callable<Integer>() {
                public Integer call() {
                    return Integer.valueOf(VideoCaptureCamera.this.stopCapture_l());
                }
            })).intValue();
        }
        return -1;
    }

    private boolean isZoomSupported(Camera.Parameters parameters) {
        if (parameters != null) {
            if (parameters.isZoomSupported()) {
                return true;
            }
            Logging.w(TAG, "camera zoom is not supported ");
        }
        return false;
    }
}
