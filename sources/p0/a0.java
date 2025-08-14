package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi
public class a0 implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f13341a = Arrays.asList(new String[]{"sunfish", "bramble", "redfin", "barbet"});

    static boolean b() {
        if (!"Google".equals(Build.MANUFACTURER) || !f13341a.contains(Build.DEVICE.toLowerCase(Locale.getDefault()))) {
            return false;
        }
        return true;
    }
}
