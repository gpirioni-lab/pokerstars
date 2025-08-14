package n0;

import android.hardware.camera2.CameraAccessException;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@RequiresApi
public class j extends Exception {
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    static final Set<Integer> f12450c = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{4, 5, 1, 2, 3})));
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    static final Set<Integer> f12451d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{Integer.valueOf(RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS), 10002})));

    /* renamed from: a  reason: collision with root package name */
    private final int f12452a;

    /* renamed from: b  reason: collision with root package name */
    private final CameraAccessException f12453b;

    public j(int i10, @Nullable String str, @Nullable Throwable th2) {
        super(a(i10, str), th2);
        this.f12452a = i10;
        this.f12453b = f12450c.contains(Integer.valueOf(i10)) ? new CameraAccessException(i10, str, th2) : null;
    }

    private static String a(int i10, String str) {
        return String.format("%s (%d): %s", new Object[]{c(i10), Integer.valueOf(i10), str});
    }

    @Nullable
    private static String b(int i10) {
        if (i10 == 1) {
            return "The camera is disabled due to a device policy, and cannot be opened.";
        }
        if (i10 == 2) {
            return "The camera device is removable and has been disconnected from the Android device, or the camera service has shut down the connection due to a higher-priority access request for the camera device.";
        }
        if (i10 == 3) {
            return "The camera device is currently in the error state; no further calls to it will succeed.";
        }
        if (i10 == 4) {
            return "The camera device is in use already";
        }
        if (i10 == 5) {
            return "The system-wide limit for number of open cameras has been reached, and more camera devices cannot be opened until previous instances are closed.";
        }
        if (i10 == 10001) {
            return "Some API 28 devices cannot access the camera when the device is in \"Do Not Disturb\" mode. The camera will not be accessible until \"Do Not Disturb\" mode is disabled.";
        }
        if (i10 != 10002) {
            return null;
        }
        return "Failed to create CameraCharacteristics.";
    }

    @NonNull
    private static String c(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? i10 != 1000 ? i10 != 10001 ? i10 != 10002 ? "<UNKNOWN ERROR>" : "CAMERA_CHARACTERISTICS_CREATION_ERROR" : "CAMERA_UNAVAILABLE_DO_NOT_DISTURB" : "CAMERA_DEPRECATED_HAL" : "MAX_CAMERAS_IN_USE" : "CAMERA_IN_USE" : "CAMERA_ERROR" : "CAMERA_DISCONNECTED" : "CAMERA_DISABLED";
    }

    @NonNull
    public static j e(@NonNull CameraAccessException cameraAccessException) {
        if (cameraAccessException != null) {
            return new j(cameraAccessException);
        }
        throw new NullPointerException("cameraAccessException should not be null");
    }

    public final int d() {
        return this.f12452a;
    }

    public j(int i10, @Nullable Throwable th2) {
        super(b(i10), th2);
        this.f12452a = i10;
        this.f12453b = f12450c.contains(Integer.valueOf(i10)) ? new CameraAccessException(i10, (String) null, th2) : null;
    }

    private j(@NonNull CameraAccessException cameraAccessException) {
        super(cameraAccessException.getMessage(), cameraAccessException.getCause());
        this.f12452a = cameraAccessException.getReason();
        this.f12453b = cameraAccessException;
    }
}
