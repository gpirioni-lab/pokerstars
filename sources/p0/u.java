package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;

@RequiresApi
public class u implements i2 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f13357a = Arrays.asList(new String[]{"Pixel 2", "Pixel 2 XL", "Pixel 3", "Pixel 3 XL"});

    static boolean b() {
        if (!f13357a.contains(Build.MODEL) || !"Google".equals(Build.MANUFACTURER) || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        return true;
    }
}
