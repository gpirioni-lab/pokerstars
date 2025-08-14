package androidx.core.os;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

final class l implements m {

    /* renamed from: c  reason: collision with root package name */
    private static final Locale[] f4548c = new Locale[0];

    /* renamed from: d  reason: collision with root package name */
    private static final Locale f4549d = new Locale("en", "XA");

    /* renamed from: e  reason: collision with root package name */
    private static final Locale f4550e = new Locale("ar", "XB");

    /* renamed from: f  reason: collision with root package name */
    private static final Locale f4551f = k.b("en-Latn");

    /* renamed from: a  reason: collision with root package name */
    private final Locale[] f4552a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4553b;

    @RequiresApi
    static class a {
        static String a(Locale locale) {
            return locale.getScript();
        }
    }

    l(@NonNull Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f4552a = f4548c;
            this.f4553b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < localeArr.length) {
            Locale locale = localeArr[i10];
            if (locale != null) {
                if (!hashSet.contains(locale)) {
                    Locale locale2 = (Locale) locale.clone();
                    arrayList.add(locale2);
                    j(sb2, locale2);
                    if (i10 < localeArr.length - 1) {
                        sb2.append(',');
                    }
                    hashSet.add(locale2);
                }
                i10++;
            } else {
                throw new NullPointerException("list[" + i10 + "] is null");
            }
        }
        this.f4552a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f4553b = sb2.toString();
    }

    private Locale d(Collection<String> collection, boolean z10) {
        int e10 = e(collection, z10);
        if (e10 == -1) {
            return null;
        }
        return this.f4552a[e10];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001b, code lost:
        if (r6 < Integer.MAX_VALUE) goto L_0x0021;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int e(java.util.Collection<java.lang.String> r5, boolean r6) {
        /*
            r4 = this;
            java.util.Locale[] r0 = r4.f4552a
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r1 != r3) goto L_0x0008
            return r2
        L_0x0008:
            int r0 = r0.length
            if (r0 != 0) goto L_0x000d
            r5 = -1
            return r5
        L_0x000d:
            r0 = 2147483647(0x7fffffff, float:NaN)
            if (r6 == 0) goto L_0x001e
            java.util.Locale r6 = f4551f
            int r6 = r4.f(r6)
            if (r6 != 0) goto L_0x001b
            return r2
        L_0x001b:
            if (r6 >= r0) goto L_0x001e
            goto L_0x0021
        L_0x001e:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L_0x0021:
            java.util.Iterator r5 = r5.iterator()
        L_0x0025:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L_0x0040
            java.lang.Object r1 = r5.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.Locale r1 = androidx.core.os.k.b(r1)
            int r1 = r4.f(r1)
            if (r1 != 0) goto L_0x003c
            return r2
        L_0x003c:
            if (r1 >= r6) goto L_0x0025
            r6 = r1
            goto L_0x0025
        L_0x0040:
            if (r6 != r0) goto L_0x0043
            return r2
        L_0x0043:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.l.e(java.util.Collection, boolean):int");
    }

    private int f(Locale locale) {
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f4552a;
            if (i10 >= localeArr.length) {
                return Integer.MAX_VALUE;
            }
            if (i(locale, localeArr[i10]) > 0) {
                return i10;
            }
            i10++;
        }
    }

    private static String g(Locale locale) {
        String a10 = a.a(locale);
        if (!a10.isEmpty()) {
            return a10;
        }
        return "";
    }

    private static boolean h(Locale locale) {
        return f4549d.equals(locale) || f4550e.equals(locale);
    }

    private static int i(Locale locale, Locale locale2) {
        if (locale.equals(locale2)) {
            return 1;
        }
        if (!locale.getLanguage().equals(locale2.getLanguage()) || h(locale) || h(locale2)) {
            return 0;
        }
        String g10 = g(locale);
        if (!g10.isEmpty()) {
            return g10.equals(g(locale2)) ? 1 : 0;
        }
        String country = locale.getCountry();
        if (country.isEmpty() || country.equals(locale2.getCountry())) {
            return 1;
        }
        return 0;
    }

    @VisibleForTesting
    static void j(StringBuilder sb2, Locale locale) {
        sb2.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country != null && !country.isEmpty()) {
            sb2.append('-');
            sb2.append(locale.getCountry());
        }
    }

    public String a() {
        return this.f4553b;
    }

    @Nullable
    public Object b() {
        return null;
    }

    public Locale c(@NonNull String[] strArr) {
        return d(Arrays.asList(strArr), false);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        Locale[] localeArr = ((l) obj).f4552a;
        if (this.f4552a.length != localeArr.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Locale[] localeArr2 = this.f4552a;
            if (i10 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i10].equals(localeArr[i10])) {
                return false;
            }
            i10++;
        }
    }

    public Locale get(int i10) {
        if (i10 >= 0) {
            Locale[] localeArr = this.f4552a;
            if (i10 < localeArr.length) {
                return localeArr[i10];
            }
        }
        return null;
    }

    public int hashCode() {
        int i10 = 1;
        for (Locale hashCode : this.f4552a) {
            i10 = (i10 * 31) + hashCode.hashCode();
        }
        return i10;
    }

    public boolean isEmpty() {
        return this.f4552a.length == 0;
    }

    public int size() {
        return this.f4552a.length;
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[");
        int i10 = 0;
        while (true) {
            Locale[] localeArr = this.f4552a;
            if (i10 < localeArr.length) {
                sb2.append(localeArr[i10]);
                if (i10 < this.f4552a.length - 1) {
                    sb2.append(',');
                }
                i10++;
            } else {
                sb2.append("]");
                return sb2.toString();
            }
        }
    }
}
