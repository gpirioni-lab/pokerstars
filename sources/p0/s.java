package p0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import n0.f0;

@RequiresApi
public class s implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f13354a = Arrays.asList(new String[]{"sm-j700f", "sm-j710f"});

    static boolean b(@NonNull f0 f0Var) {
        if (!f13354a.contains(Build.MODEL.toLowerCase(Locale.US)) || ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() != 0) {
            return false;
        }
        return true;
    }
}
