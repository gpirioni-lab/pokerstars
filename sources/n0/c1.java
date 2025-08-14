package n0;

import android.content.Context;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

@RequiresApi
class c1 extends b1 {
    c1(@NonNull Context context) {
        super(context);
    }

    @NonNull
    public CameraCharacteristics b(@NonNull String str) throws j {
        try {
            return this.f12436a.getCameraCharacteristics(str);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }

    public void c(@NonNull String str, @NonNull Executor executor, @NonNull CameraDevice.StateCallback stateCallback) throws j {
        try {
            this.f12436a.openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e10) {
            throw j.e(e10);
        }
    }
}
