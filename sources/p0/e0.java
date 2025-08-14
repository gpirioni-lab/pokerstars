package p0;

import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.camera.core.impl.i2;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

@RequiresApi
public class e0 implements i2 {

    /* renamed from: a  reason: collision with root package name */
    public static final List<String> f13343a = Arrays.asList(new String[]{"mi a1", "mi a2", "mi a2 lite", "redmi 4x", "redmi 5a", "redmi 6 pro"});

    static boolean b() {
        return f13343a.contains(Build.MODEL.toLowerCase(Locale.US));
    }
}
