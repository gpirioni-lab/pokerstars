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
public class t implements f0 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f13355a = Arrays.asList(new String[]{"itel w6004"});

    /* renamed from: b  reason: collision with root package name */
    private static final List<String> f13356b = Arrays.asList(new String[]{"sm-j700f", "sm-j710f"});

    static boolean b(@NonNull f0 f0Var) {
        boolean z10;
        List<String> list = f13356b;
        String str = Build.MODEL;
        Locale locale = Locale.US;
        if (!list.contains(str.toLowerCase(locale)) || ((Integer) f0Var.a(CameraCharacteristics.LENS_FACING)).intValue() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean contains = f13355a.contains(str.toLowerCase(locale));
        if (z10 || contains) {
            return true;
        }
        return false;
    }
}
