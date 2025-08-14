package we;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public final class t0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final t0 f28787a = new t0();

    private t0() {
    }

    @NotNull
    public final Locale a(@NotNull Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT >= 24) {
            return configuration.getLocales().get(0);
        }
        return configuration.locale;
    }
}
