package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi
public class y implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final List<String> f13361a = Arrays.asList(new String[]{"NEXUS 4"});

    static boolean c() {
        if (!"GOOGLE".equalsIgnoreCase(Build.BRAND) || Build.VERSION.SDK_INT >= 23 || !f13361a.contains(Build.MODEL.toUpperCase(Locale.US))) {
            return false;
        }
        return true;
    }

    public int b() {
        return 2;
    }
}
