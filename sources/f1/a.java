package f1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;

@RequiresApi
public class a implements i2 {
    private static boolean b() {
        return "Sony".equalsIgnoreCase(Build.BRAND) && "G3125".equalsIgnoreCase(Build.MODEL);
    }

    static boolean c() {
        return b();
    }
}
