package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

public final class f {

    @RequiresApi
    static class a {
        static LocaleList a(Configuration configuration) {
            return configuration.getLocales();
        }
    }

    @NonNull
    public static k a(@NonNull Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return k.j(a.a(configuration));
        }
        return k.a(configuration.locale);
    }
}
