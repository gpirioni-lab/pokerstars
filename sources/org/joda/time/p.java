package org.joda.time;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class p implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    private static final Map<p, Object> f45464d = new HashMap(32);

    /* renamed from: e  reason: collision with root package name */
    static int f45465e = 0;

    /* renamed from: f  reason: collision with root package name */
    static int f45466f = 1;

    /* renamed from: g  reason: collision with root package name */
    static int f45467g = 2;

    /* renamed from: h  reason: collision with root package name */
    static int f45468h = 3;

    /* renamed from: i  reason: collision with root package name */
    static int f45469i = 4;

    /* renamed from: j  reason: collision with root package name */
    static int f45470j = 5;

    /* renamed from: k  reason: collision with root package name */
    static int f45471k = 6;

    /* renamed from: l  reason: collision with root package name */
    static int f45472l = 7;

    /* renamed from: m  reason: collision with root package name */
    private static p f45473m = null;

    /* renamed from: n  reason: collision with root package name */
    private static p f45474n = null;

    /* renamed from: o  reason: collision with root package name */
    private static p f45475o = null;

    /* renamed from: p  reason: collision with root package name */
    private static p f45476p = null;
    private static final long serialVersionUID = 2274324892792009998L;

    /* renamed from: a  reason: collision with root package name */
    private final String f45477a;

    /* renamed from: b  reason: collision with root package name */
    private final i[] f45478b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f45479c;

    protected p(String str, i[] iVarArr, int[] iArr) {
        this.f45477a = str;
        this.f45478b = iVarArr;
        this.f45479c = iArr;
    }

    public static p a() {
        p pVar = f45474n;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p("DayTime", new i[]{i.b(), i.g(), i.i(), i.k(), i.h()}, new int[]{-1, -1, -1, 0, 1, 2, 3, 4});
        f45474n = pVar2;
        return pVar2;
    }

    public static p g() {
        p pVar = f45476p;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p("Seconds", new i[]{i.k()}, new int[]{-1, -1, -1, -1, -1, -1, 0, -1});
        f45476p = pVar2;
        return pVar2;
    }

    public static p j() {
        p pVar = f45473m;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p("Standard", new i[]{i.n(), i.j(), i.l(), i.b(), i.g(), i.i(), i.k(), i.h()}, new int[]{0, 1, 2, 3, 4, 5, 6, 7});
        f45473m = pVar2;
        return pVar2;
    }

    public static p k() {
        p pVar = f45475o;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p("Time", new i[]{i.g(), i.i(), i.k(), i.h()}, new int[]{-1, -1, -1, -1, 0, 1, 2, 3});
        f45475o = pVar2;
        return pVar2;
    }

    public i b(int i10) {
        return this.f45478b[i10];
    }

    /* access modifiers changed from: package-private */
    public int c(v vVar, int i10) {
        int i11 = this.f45479c[i10];
        if (i11 == -1) {
            return 0;
        }
        return vVar.getValue(i11);
    }

    public String d() {
        return this.f45477a;
    }

    public int e(i iVar) {
        int i10 = i();
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f45478b[i11].equals(iVar)) {
                return i11;
            }
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        return Arrays.equals(this.f45478b, ((p) obj).f45478b);
    }

    public boolean f(i iVar) {
        return e(iVar) >= 0;
    }

    /* access modifiers changed from: package-private */
    public boolean h(v vVar, int i10, int[] iArr, int i11) {
        int i12 = this.f45479c[i10];
        if (i12 != -1) {
            iArr[i12] = i11;
            return true;
        }
        throw new UnsupportedOperationException("Field is not supported");
    }

    public int hashCode() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            i[] iVarArr = this.f45478b;
            if (i10 >= iVarArr.length) {
                return i11;
            }
            i11 += iVarArr[i10].hashCode();
            i10++;
        }
    }

    public int i() {
        return this.f45478b.length;
    }

    public String toString() {
        return "PeriodType[" + d() + "]";
    }
}
