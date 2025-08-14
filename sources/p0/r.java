package p0;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import n0.f0;

@RequiresApi
public class r implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f13353a = Arrays.asList(new String[]{"PIXEL 3A", "PIXEL 3A XL"});

    static boolean b(@NonNull f0 f0Var) {
        if (!f13353a.contains(Build.MODEL.toUpperCase(Locale.US)) || ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() != 1) {
            return false;
        }
        return true;
    }
}
