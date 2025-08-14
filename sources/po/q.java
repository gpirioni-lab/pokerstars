package po;

import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.joda.time.d;
import org.joda.time.e;
import org.joda.time.j;

class q {

    /* renamed from: p  reason: collision with root package name */
    private static ConcurrentMap<Locale, q> f45786p = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    private final String[] f45787a;

    /* renamed from: b  reason: collision with root package name */
    private final String[] f45788b;

    /* renamed from: c  reason: collision with root package name */
    private final String[] f45789c;

    /* renamed from: d  reason: collision with root package name */
    private final String[] f45790d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f45791e;

    /* renamed from: f  reason: collision with root package name */
    private final String[] f45792f;

    /* renamed from: g  reason: collision with root package name */
    private final TreeMap<String, Integer> f45793g;

    /* renamed from: h  reason: collision with root package name */
    private final TreeMap<String, Integer> f45794h;

    /* renamed from: i  reason: collision with root package name */
    private final TreeMap<String, Integer> f45795i;

    /* renamed from: j  reason: collision with root package name */
    private final int f45796j;

    /* renamed from: k  reason: collision with root package name */
    private final int f45797k;

    /* renamed from: l  reason: collision with root package name */
    private final int f45798l;

    /* renamed from: m  reason: collision with root package name */
    private final int f45799m;

    /* renamed from: n  reason: collision with root package name */
    private final int f45800n;

    /* renamed from: o  reason: collision with root package name */
    private final int f45801o;

    private q(Locale locale) {
        DateFormatSymbols d10 = e.d(locale);
        this.f45787a = d10.getEras();
        this.f45788b = s(d10.getWeekdays());
        this.f45789c = s(d10.getShortWeekdays());
        this.f45790d = t(d10.getMonths());
        this.f45791e = t(d10.getShortMonths());
        this.f45792f = d10.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i10 = 0; i10 < 13; i10++) {
            numArr[i10] = Integer.valueOf(i10);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap<String, Integer> treeMap = new TreeMap<>(comparator);
        this.f45793g = treeMap;
        b(treeMap, this.f45787a, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap<String, Integer> treeMap2 = new TreeMap<>(comparator);
        this.f45794h = treeMap2;
        b(treeMap2, this.f45788b, numArr);
        b(treeMap2, this.f45789c, numArr);
        a(treeMap2, 1, 7, numArr);
        TreeMap<String, Integer> treeMap3 = new TreeMap<>(comparator);
        this.f45795i = treeMap3;
        b(treeMap3, this.f45790d, numArr);
        b(treeMap3, this.f45791e, numArr);
        a(treeMap3, 1, 12, numArr);
        this.f45796j = o(this.f45787a);
        this.f45797k = o(this.f45788b);
        this.f45798l = o(this.f45789c);
        this.f45799m = o(this.f45790d);
        this.f45800n = o(this.f45791e);
        this.f45801o = o(this.f45792f);
    }

    private static void a(TreeMap<String, Integer> treeMap, int i10, int i11, Integer[] numArr) {
        while (i10 <= i11) {
            treeMap.put(String.valueOf(i10).intern(), numArr[i10]);
            i10++;
        }
    }

    private static void b(TreeMap<String, Integer> treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length >= 0) {
                String str = strArr[length];
                if (str != null) {
                    treeMap.put(str, numArr[length]);
                }
            } else {
                return;
            }
        }
    }

    static q h(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        q qVar = f45786p.get(locale);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(locale);
        q putIfAbsent = f45786p.putIfAbsent(locale, qVar2);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        return qVar2;
    }

    private static int o(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i10 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i10;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i10) {
                i10 = length;
            }
        }
    }

    private static String[] s(String[] strArr) {
        String[] strArr2 = new String[8];
        int i10 = 1;
        while (i10 < 8) {
            strArr2[i10] = strArr[i10 < 7 ? i10 + 1 : 1];
            i10++;
        }
        return strArr2;
    }

    private static String[] t(String[] strArr) {
        String[] strArr2 = new String[13];
        for (int i10 = 1; i10 < 13; i10++) {
            strArr2[i10] = strArr[i10 - 1];
        }
        return strArr2;
    }

    public int c(String str) {
        Integer num = this.f45794h.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new j(d.B(), str);
    }

    public String d(int i10) {
        return this.f45789c[i10];
    }

    public String e(int i10) {
        return this.f45788b[i10];
    }

    public int f(String str) {
        Integer num = this.f45793g.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new j(d.D(), str);
    }

    public String g(int i10) {
        return this.f45787a[i10];
    }

    public int i() {
        return this.f45797k;
    }

    public int j() {
        return this.f45796j;
    }

    public int k() {
        return this.f45801o;
    }

    public int l() {
        return this.f45799m;
    }

    public int m(String str) {
        String[] strArr = this.f45792f;
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                throw new j(d.H(), str);
            }
        } while (!strArr[length].equalsIgnoreCase(str));
        return length;
    }

    public String n(int i10) {
        return this.f45792f[i10];
    }

    public int p(String str) {
        Integer num = this.f45795i.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new j(d.O(), str);
    }

    public String q(int i10) {
        return this.f45791e[i10];
    }

    public String r(int i10) {
        return this.f45790d[i10];
    }
}
