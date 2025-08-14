package androidx.core.text;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    private static final Locale f4650a = new Locale("", "");

    @RequiresApi
    static class a {
        static int a(Locale locale) {
            return TextUtils.getLayoutDirectionFromLocale(locale);
        }
    }

    public static int a(@Nullable Locale locale) {
        return a.a(locale);
    }
}
