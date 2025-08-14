package io.agora.rtc.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.util.Log;
import com.plaid.internal.f;
import io.agora.rtc.gl.EglBase;
import io.agora.rtc.internal.DeviceUtils;
import io.agora.rtc.internal.Logging;

public class VideoCaptureFactory {
    private static final int ANDROID_CAMERA1 = 0;
    private static final int ANDROID_CAMERA2 = 1;
    private static final int ANDROID_CAMERA_NOT_DEFINE = -1;
    private static final String TAG = "CAM-FACTORY";

    static class AndroidCameraInfo {
        AndroidCameraInfo() {
        }

        /* access modifiers changed from: private */
        public static int getNumberOfCameras(Context context) {
            int i10 = 0;
            if (Build.VERSION.SDK_INT >= 23 || context.getPackageManager().checkPermission("android.permission.CAMERA", context.getPackageName()) == 0) {
                if (VideoCaptureFactory.isLReleaseOrLater()) {
                    i10 = VideoCaptureCamera2.getNumberOfCameras(context);
                }
                if (i10 == 0) {
                    return VideoCaptureCamera.getNumberOfCameras();
                }
                return i10;
            }
            Log.e(VideoCaptureFactory.TAG, "Missing android.permission.CAMERA permission, no system camera available");
            return 0;
        }
    }

    public static void cacheLowPowerFlag(Context context, int i10) {
        SharedPreferences.Editor edit = context.getSharedPreferences("CamCapsLowPower", 0).edit();
        edit.putInt("Cam_LowPower", i10);
        edit.commit();
    }

    public static boolean checkCamera2Availability(int i10, Context context, int i11) {
        if (i11 == 1 && isLReleaseOrLater()) {
            return true;
        }
        if (i11 != -1 || !isLReleaseOrLater() || VideoCaptureCamera2.isLegacyDevice(context, i10)) {
            return false;
        }
        return true;
    }

    public static VideoCapture createVideoCapture(Context context, int i10, int i11, int i12, int i13, EglBase.Context context2, long j10) {
        Logging.i(TAG, "createVideoCapture id: " + i10 + " select: " + i11 + " pqFirst: " + i12 + " lowPowerFlag: " + i13);
        if (i13 != fetchLowPowerFlag(context)) {
            cacheLowPowerFlag(context, i13);
            VideoCapture.clearCapabilityCache(context);
        }
        if (checkCamera2Availability(i10, context, i11)) {
            Logging.d(TAG, "create CAMERA2, id:" + i10);
            return new VideoCaptureCamera2(context, i10, i12, context2, j10);
        }
        Logging.d(TAG, "create CAMERA1, id:" + i10);
        return new VideoCaptureCamera(context, i10, i12, context2, j10);
    }

    public static int fetchLowPowerFlag(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("CamCapsLowPower", 0);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("Cam_LowPower", -1);
        }
        return 0;
    }

    public static String getCapabilities(int i10, Context context, int i11) {
        String str;
        if (checkCamera2Availability(i10, context, i11)) {
            str = VideoCapture.fetchCapability(i10, context, VideoCaptureCamera2.getCaptureName());
        } else {
            str = VideoCapture.fetchCapability(i10, context, VideoCaptureCamera.getCaptureName());
        }
        if (str == null) {
            Logging.e(TAG, "Capability hasn't been created");
        } else {
            printCameraInfo(str);
        }
        return str;
    }

    public static String getDeviceName(int i10, Context context, int i11) {
        if (checkCamera2Availability(i10, context, i11)) {
            return VideoCaptureCamera2.getName(i10, context);
        }
        return VideoCaptureCamera.getName(i10);
    }

    public static int getDeviceOrientation(int i10, Context context, int i11) {
        if (checkCamera2Availability(i10, context, i11)) {
            return VideoCaptureCamera2.getSensorOrientation(i10, context);
        }
        return VideoCaptureCamera.getSensorOrientation(i10);
    }

    public static int getFrontCameraIndex(Context context) {
        int selectFrontCamera = DeviceUtils.selectFrontCamera(context);
        Logging.i(TAG, "getFrontCameraIndex  = " + selectFrontCamera);
        return selectFrontCamera;
    }

    public static int getNumberOfCameras(Context context) {
        return AndroidCameraInfo.getNumberOfCameras(context);
    }

    public static boolean isLReleaseOrLater() {
        String str = Build.DEVICE;
        if ("ocean".equalsIgnoreCase(str) && "oe106".equalsIgnoreCase(Build.MODEL)) {
            return false;
        }
        if ("trident".equalsIgnoreCase(str) && "de106".equalsIgnoreCase(Build.MODEL)) {
            return false;
        }
        if (("shark".equalsIgnoreCase(str) && "skr-a0".equalsIgnoreCase(Build.MODEL)) || "hnnem-h".equalsIgnoreCase(str)) {
            return false;
        }
        if ((!"on7xelte".equals(str) || !"SM-G610F".equals(Build.MODEL)) && !"m2c".equals(str)) {
            String str2 = Build.MODEL;
            if (!"M578CA".equals(str2)) {
                String str3 = Build.MANUFACTURER;
                if ("samsung".equalsIgnoreCase(str3) && str2 != null && (str2.contains("SM-G930") || str2.contains("SM-G935") || str2.contains("SM-G950") || str2.contains("SM-G955") || "SC-02H".equals(str2) || "SCV33".equals(str2) || "SC-02J".equals(str2) || "SCV36".equals(str2) || "SM-G892A".equals(str2) || "SM-G892U".equals(str2) || "SC-03J".equals(str2) || "SCV35".equals(str2))) {
                    return false;
                }
                if (!"oneplus".equalsIgnoreCase(str3) || str2.contains("ONEPLUS A6")) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static int printCameraInfo(String str) {
        String str2;
        int length = (str.length() / f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE) + 1;
        for (int i10 = 0; i10 < length; i10++) {
            try {
                String str3 = "lines = " + length + ":";
                if (i10 == length - 1) {
                    str2 = str3 + str.substring(i10 * f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, str.length());
                } else {
                    str2 = str3 + str.substring(i10 * f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE, (i10 + 1) * f.SDK_ASSET_ILLUSTRATION_SDK_NAVBAR_PLAID_LOGO_VALUE);
                }
                Logging.d("CameraInfo", str2);
            } catch (IndexOutOfBoundsException e10) {
                e10.printStackTrace();
            }
        }
        return 0;
    }
}
