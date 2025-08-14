package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.text.e;
import java.util.Locale;

public final class k {

    /* renamed from: b  reason: collision with root package name */
    private static final k f4545b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    private final m f4546a;

    @RequiresApi
    static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final Locale[] f4547a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        static Locale a(String str) {
            return Locale.forLanguageTag(str);
        }

        private static boolean b(Locale locale) {
            for (Locale equals : f4547a) {
                if (equals.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        static boolean c(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || b(locale) || b(locale2)) {
                return false;
            }
            String a10 = e.a(locale);
            if (!a10.isEmpty()) {
                return a10.equals(e.a(locale2));
            }
            String country = locale.getCountry();
            if (country.isEmpty() || country.equals(locale2.getCountry())) {
                return true;
            }
            return false;
        }
    }

    @RequiresApi
    static class b {
        static LocaleList a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        static LocaleList b() {
            return LocaleList.getAdjustedDefault();
        }

        static LocaleList c() {
            return LocaleList.getDefault();
        }
    }

    private k(m mVar) {
        this.f4546a = mVar;
    }

    @NonNull
    public static k a(@NonNull Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return j(b.a(localeArr));
        }
        return new k(new l(localeArr));
    }

    static Locale b(String str) {
        if (str.contains("-")) {
            String[] split = str.split("-", -1);
            if (split.length > 2) {
                return new Locale(split[0], split[1], split[2]);
            }
            if (split.length > 1) {
                return new Locale(split[0], split[1]);
            }
            if (split.length == 1) {
                return new Locale(split[0]);
            }
        } else if (!str.contains("_")) {
            return new Locale(str);
        } else {
            String[] split2 = str.split("_", -1);
            if (split2.length > 2) {
                return new Locale(split2[0], split2[1], split2[2]);
            }
            if (split2.length > 1) {
                return new Locale(split2[0], split2[1]);
            }
            if (split2.length == 1) {
                return new Locale(split2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + "]");
    }

    @NonNull
    public static k c(@Nullable String str) {
        if (str == null || str.isEmpty()) {
            return e();
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.a(split[i10]);
        }
        return a(localeArr);
    }

    @NonNull
    public static k e() {
        return f4545b;
    }

    @RequiresApi
    @NonNull
    public static k j(@NonNull LocaleList localeList) {
        return new k(new n(localeList));
    }

    @Nullable
    public Locale d(int i10) {
        return this.f4546a.get(i10);
    }

    public boolean equals(Object obj) {
        return (obj instanceof k) && this.f4546a.equals(((k) obj).f4546a);
    }

    @Nullable
    public Locale f(@NonNull String[] strArr) {
        return this.f4546a.c(strArr);
    }

    public boolean g() {
        return this.f4546a.isEmpty();
    }

    public int h() {
        return this.f4546a.size();
    }

    public int hashCode() {
        return this.f4546a.hashCode();
    }

    @NonNull
    public String i() {
        return this.f4546a.a();
    }

    @NonNull
    public String toString() {
        return this.f4546a.toString();
    }
}
