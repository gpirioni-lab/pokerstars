package p0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import n0.f0;

@RequiresApi
public class c implements i2 {
    static boolean c(@NonNull f0 f0Var) {
        Integer num = (Integer) f0Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && num.intValue() == 2 && Build.VERSION.SDK_INT == 21) {
            return true;
        }
        return false;
    }

    public int b() {
        return 2;
    }
}
