package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Locale;

@RequiresApi
public class c0 implements i2 {
    static boolean b() {
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        if (!"SAMSUNG".equals(str.toUpperCase(locale)) || !Build.MODEL.toUpperCase(locale).startsWith("SM-A716")) {
            return false;
        }
        return true;
    }
}
