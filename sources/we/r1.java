package we;

import android.os.Build;
import com.pokerstars.mf.d1;
import org.jetbrains.annotations.NotNull;

public final class r1 {
    @NotNull
    public static final String a() {
        try {
            String property = System.getProperty("os.arch");
            if (property == null) {
                return "";
            }
            return property;
        } catch (Exception e10) {
            d1.f(e10);
            return "";
        }
    }

    public static final boolean b() {
        return Build.VERSION.SDK_INT >= 30;
    }
}
