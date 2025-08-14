package f1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@RequiresApi
public class n implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<String> f11148a = new HashSet(Arrays.asList(new String[]{"HWELE", "HW-02L", "HWVOG", "HWYAL", "HWLYA", "HWCOL", "HWPAR"}));

    /* renamed from: b  reason: collision with root package name */
    private static final Set<String> f11149b = new HashSet(Arrays.asList(new String[]{"ELS-AN00", "ELS-TN00", "ELS-NX9", "ELS-N04"}));

    static boolean b() {
        if ("Huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            Set<String> set = f11148a;
            String str = Build.DEVICE;
            Locale locale = Locale.US;
            if (set.contains(str.toUpperCase(locale)) || f11149b.contains(Build.MODEL.toUpperCase(locale))) {
                return true;
            }
        }
        return false;
    }
}
