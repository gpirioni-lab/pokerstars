package n0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.concurrent.Executor;

@RequiresApi
class b1 extends d1 {
    b1(@NonNull Context context) {
        super(context, (Object) null);
    }

    static b1 g(@NonNull Context context) {
        return new b1(context);
    }

    private boolean h(@NonNull Throwable th2) {
        return Build.VERSION.SDK_INT == 28 && i(th2);
    }

    private static boolean i(@NonNull Throwable th2) {
        StackTraceElement[] stackTrace;
        if (!th2.getClass().equals(RuntimeException.class) || (stackTrace = th2.getStackTrace()) == null || stackTrace.length < 0) {
            return false;
        }
        return "_enableShutterSound".equals(stackTrace[0].getMethodName());
    }

    private void j(@NonNull Throwable th2) throws j {
        throw new j(RtcEngineEvent.EvtType.EVT_LOOKUP_CHANNEL_SUCCESS, th2);
    }

    public void a(@NonNull Executor executor, @NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f12436a.registerAvailabilityCallback(executor, availabilityCallback);
    }

    @NonNull
    public CameraCharacteristics b(@NonNull String str) throws j {
        try {
            return super.b(str);
        } catch (RuntimeException e10) {
            if (h(e10)) {
                j(e10);
            }
            throw e10;
        }
    }

    public void c(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws j {
        try {
            this.f12436a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        } catch (IllegalArgumentException | SecurityException e11) {
            throw e11;
        } catch (RuntimeException e12) {
            if (h(e12)) {
                j(e12);
            }
            throw e12;
        }
    }

    public void e(@NonNull CameraManager.AvailabilityCallback availabilityCallback) {
        this.f12436a.unregisterAvailabilityCallback(availabilityCallback);
    }
}
