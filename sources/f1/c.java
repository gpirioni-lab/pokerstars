package f1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

@RequiresApi
public class c implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f11145a = new HashSet(Arrays.asList(new String[]{"samsungexynos7570", "samsungexynos7870", "qcom"}));

    static boolean b() {
        if (!"SAMSUNG".equalsIgnoreCase(Build.BRAND) || !f11145a.contains(Build.HARDWARE.toLowerCase())) {
            return false;
        }
        return true;
    }
}
