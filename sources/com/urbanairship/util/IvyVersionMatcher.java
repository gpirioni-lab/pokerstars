package com.urbanairship.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.urbanairship.Predicate;
import com.urbanairship.json.JsonSerializable;
import com.urbanairship.json.JsonValue;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import yi.e;
import yi.f;
import yi.g;

public class IvyVersionMatcher implements Predicate<String>, JsonSerializable {

    /* renamed from: c  reason: collision with root package name */
    private static final String f38027c;

    /* renamed from: d  reason: collision with root package name */
    private static final String f38028d;

    /* renamed from: e  reason: collision with root package name */
    private static final String f38029e;

    /* renamed from: f  reason: collision with root package name */
    private static final String f38030f;

    /* renamed from: g  reason: collision with root package name */
    private static final String f38031g;

    /* renamed from: h  reason: collision with root package name */
    private static final Pattern f38032h;

    /* renamed from: i  reason: collision with root package name */
    private static final Pattern f38033i;

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f38034j = Pattern.compile("^(.*)\\+$");

    /* renamed from: a  reason: collision with root package name */
    private final Predicate<String> f38035a;

    /* renamed from: b  reason: collision with root package name */
    private final String f38036b;

    private static class a implements Comparable<a> {

        /* renamed from: a  reason: collision with root package name */
        final int[] f38037a = {0, 0, 0};

        /* renamed from: b  reason: collision with root package name */
        final String f38038b;

        public a(@NonNull String str) {
            String i10 = IvyVersionMatcher.i(str);
            this.f38038b = i10;
            String[] split = i10.split("\\.");
            int i11 = 0;
            while (i11 < 3 && split.length > i11) {
                this.f38037a[i11] = Integer.parseInt(split[i11]);
                i11++;
            }
        }

        /* renamed from: a */
        public int compareTo(@NonNull a aVar) {
            for (int i10 = 0; i10 < 3; i10++) {
                int i11 = this.f38037a[i10] - aVar.f38037a[i10];
                if (i11 != 0) {
                    return i11 > 0 ? 1 : -1;
                }
            }
            return 0;
        }
    }

    static {
        Locale locale = Locale.US;
        String format = String.format(locale, "([\\%s\\%s\\%s])", new Object[]{"[", "]", "("});
        f38027c = format;
        String format2 = String.format(locale, "([\\%s\\%s\\%s])", new Object[]{"]", "[", ")"});
        f38028d = format2;
        String format3 = String.format("%s?%s?", new Object[]{"([0-9]+)(\\.[0-9]+)?(\\.[0-9]+)", "(?:-[a-zA-Z0-9]+)"});
        f38029e = format3;
        String format4 = String.format(locale, "^(%s(%s)?)%s((%s)?%s)", new Object[]{format, format3, ",", format3, format2});
        f38030f = format4;
        String str = "^" + format3 + "$";
        f38031g = str;
        f38032h = Pattern.compile(format4);
        f38033i = Pattern.compile(str);
    }

    private IvyVersionMatcher(Predicate<String> predicate, String str) {
        this.f38035a = predicate;
        this.f38036b = str;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean f(String str) {
        return true;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean g(String str, String str2) {
        if (str == null) {
            return false;
        }
        return str2.startsWith(str);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ boolean h(String str, a aVar, String str2, a aVar2, String str3) {
        try {
            a aVar3 = new a(str3);
            if (!(str == null || aVar == null)) {
                if (!str.equals("[")) {
                    if (str.equals("]") && aVar3.compareTo(aVar) > 0) {
                        return false;
                    }
                } else if (aVar3.compareTo(aVar) >= 0) {
                    return false;
                }
            }
            if (str2 == null || aVar2 == null) {
                return true;
            }
            if (!str2.equals("[")) {
                if (str2.equals("]") && aVar3.compareTo(aVar2) <= 0) {
                    return false;
                }
                return true;
            } else if (aVar3.compareTo(aVar2) < 0) {
                return false;
            } else {
                return true;
            }
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @VisibleForTesting
    static String i(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        int indexOf = trim.indexOf(45);
        if (indexOf <= 0) {
            return trim;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(trim.substring(0, indexOf));
        String str2 = "+";
        if (!trim.endsWith(str2)) {
            str2 = "";
        }
        sb2.append(str2);
        return sb2.toString();
    }

    @Nullable
    private static Predicate<String> j(@NonNull String str) {
        String i10 = i(str);
        if (!f38033i.matcher(i10).matches()) {
            return null;
        }
        return new e(i10);
    }

    @Nullable
    private static Predicate<String> k(@NonNull String str) {
        Matcher matcher = f38034j.matcher(str);
        String str2 = null;
        if (!matcher.matches()) {
            return null;
        }
        if ("+".equals(str)) {
            return new f();
        }
        if (matcher.groupCount() >= 1) {
            str2 = matcher.group(1);
        }
        return new g(i(str2));
    }

    @Nullable
    private static Predicate<String> l(@NonNull String str) {
        String str2;
        a aVar;
        String str3;
        String str4;
        a aVar2;
        String str5;
        Matcher matcher = f38032h.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        if (matcher.groupCount() >= 7) {
            str2 = matcher.group(7);
        } else {
            str2 = null;
        }
        if (!UAStringUtil.isEmpty(str2)) {
            str3 = str2.substring(str2.length() - 1);
            if (str2.length() > 1) {
                aVar = new a(str2.substring(0, str2.length() - 1));
            } else {
                aVar = null;
            }
        } else {
            str3 = null;
            aVar = null;
        }
        if (matcher.groupCount() >= 1) {
            str4 = matcher.group(1);
        } else {
            str4 = null;
        }
        if (!UAStringUtil.isEmpty(str4)) {
            str5 = str4.substring(0, 1);
            if (str4.length() > 1) {
                aVar2 = new a(str4.substring(1));
            } else {
                aVar2 = null;
            }
        } else {
            str5 = null;
            aVar2 = null;
        }
        if (")".equals(str3) && aVar != null) {
            return null;
        }
        if (!"(".equals(str5) || aVar2 == null) {
            return new c(str3, aVar, str5, aVar2);
        }
        return null;
    }

    @NonNull
    public static IvyVersionMatcher newMatcher(@NonNull String str) {
        String replaceAll = str.replaceAll("\\s", "");
        Predicate<String> j10 = j(replaceAll);
        if (j10 != null) {
            return new IvyVersionMatcher(j10, replaceAll);
        }
        Predicate<String> k10 = k(replaceAll);
        if (k10 != null) {
            return new IvyVersionMatcher(k10, replaceAll);
        }
        Predicate<String> l10 = l(replaceAll);
        if (l10 != null) {
            return new IvyVersionMatcher(l10, replaceAll);
        }
        throw new IllegalArgumentException("Invalid constraint: " + replaceAll);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.f38036b, ((IvyVersionMatcher) obj).f38036b);
    }

    public int hashCode() {
        return Objects.hashCode(this.f38036b);
    }

    @NonNull
    public JsonValue toJsonValue() {
        return JsonValue.wrap(this.f38036b);
    }

    public boolean apply(@Nullable String str) {
        if (str == null) {
            return false;
        }
        return this.f38035a.apply(i(str));
    }
}
