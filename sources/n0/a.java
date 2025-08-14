package n0;

import android.hardware.camera2.CameraDevice;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

@RequiresApi
public class a {
    public static void a(@NonNull CameraDevice cameraDevice) {
        cameraDevice.close();
    }
}
