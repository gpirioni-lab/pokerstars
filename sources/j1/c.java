package j1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;

@RequiresApi
public class c implements i2 {
    static boolean b() {
        if (!"XIAOMI".equalsIgnoreCase(Build.MANUFACTURER) || !"M2101K7AG".equalsIgnoreCase(Build.MODEL)) {
            return false;
        }
        return true;
    }
}
