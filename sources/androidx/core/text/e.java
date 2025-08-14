package androidx.core.text;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static Method f4624a;

    @RequiresApi
    static class a {
        static String a(Locale locale) {
            return locale.getScript();
        }
    }

    @RequiresApi
    static class b {
        static ULocale a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        static ULocale b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        static String c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                f4624a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", new Class[]{Locale.class});
            } catch (Exception e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    @Nullable
    public static String a(@NonNull Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return b.c(b.a(b.b(locale)));
        }
        try {
            return a.a((Locale) f4624a.invoke((Object) null, new Object[]{locale}));
        } catch (InvocationTargetException e10) {
            Log.w("ICUCompat", e10);
            return a.a(locale);
        } catch (IllegalAccessException e11) {
            Log.w("ICUCompat", e11);
            return a.a(locale);
        }
    }
}
