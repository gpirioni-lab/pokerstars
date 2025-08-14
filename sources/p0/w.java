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
public class w implements f0 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f13359a = Arrays.asList(new String[]{"sm-a260f", "sm-j530f", "sm-j600g", "sm-j701f", "sm-g610f", "sm-j710mn"});

    static boolean b(@NonNull f0 f0Var) {
        if (!f13359a.contains(Build.MODEL.toLowerCase(Locale.US)) || ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() != 1) {
            return false;
        }
        return true;
    }
}
