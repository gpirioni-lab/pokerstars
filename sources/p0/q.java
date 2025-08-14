package p0;

import android.os.Build;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

@RequiresApi
public class q implements i2 {

    /* renamed from: a  reason: collision with root package name */
    private static final Set<Pair<String, String>> f13352a = new HashSet(Arrays.asList(new Pair[]{new Pair("sprd", "lemp")}));

    static boolean b() {
        Set<Pair<String, String>> set = f13352a;
        String str = Build.MANUFACTURER;
        Locale locale = Locale.US;
        return set.contains(new Pair(str.toLowerCase(locale), Build.MODEL.toLowerCase(locale)));
    }
}
