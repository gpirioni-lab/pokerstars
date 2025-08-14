package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;

@RequiresApi
public class d0 implements i2 {
    static boolean b() {
        return Build.VERSION.SDK_INT <= 23;
    }
}
