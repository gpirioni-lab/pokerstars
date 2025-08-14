package f1;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;

@RequiresApi
public class g implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f11147a = Arrays.asList(new String[]{"SM-N9208", "SM-G920V"});

    static boolean b() {
        if (Build.VERSION.SDK_INT <= 22 || f11147a.contains(Build.MODEL.toUpperCase())) {
            return true;
        }
        return false;
    }
}
