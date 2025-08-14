package p0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import n0.f0;

@RequiresApi
public class b implements i2 {
    static boolean b(@NonNull f0 f0Var) {
        if (!Build.BRAND.equalsIgnoreCase("SAMSUNG") || Build.VERSION.SDK_INT >= 33 || ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() != 0) {
            return false;
        }
        return true;
    }
}
