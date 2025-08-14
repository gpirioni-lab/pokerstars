package io.agora.rtc.utils;

import android.content.Context;
import android.os.Process;
import android.util.Log;
import io.agora.rtc.video.VideoCaptureCamera;
import io.agora.rtc.video.VideoCaptureCamera2;
import io.agora.rtc.video.VideoCaptureFactory;

public class CameraUtils {
    private static final String TAG = "CameraUtils";

    public static void checkCameraPermission(Context context) {
        if (context == null || context.checkPermission("android.permission.CAMERA", Process.myPid(), Process.myUid()) != 0) {
            throw new SecurityException("android.permission.CAMERA is not granted");
        }
    }

    public static int getNumberOfCameras(Context context) {
        try {
            return VideoCaptureFactory.getNumberOfCameras(context);
        } catch (Exception e10) {
            Log.e(TAG, e10.toString());
            return 0;
        }
    }

    public static int selectFrontCamera(Context context) {
        if (VideoCaptureFactory.isLReleaseOrLater()) {
            return VideoCaptureCamera2.getFrontCameraIndex(context);
        }
        return VideoCaptureCamera.getFrontCameraIndex();
    }
}
