package org.joda.time;

import oo.j;
import org.joda.convert.ToString;
import org.joda.time.format.k;
import org.joda.time.format.o;

public final class w extends j {

    /* renamed from: b  reason: collision with root package name */
    public static final w f45480b = new w(0);

    /* renamed from: c  reason: collision with root package name */
    public static final w f45481c = new w(1);

    /* renamed from: d  reason: collision with root package name */
    public static final w f45482d = new w(2);

    /* renamed from: e  reason: collision with root package name */
    public static final w f45483e = new w(3);

    /* renamed from: f  reason: collision with root package name */
    public static final w f45484f = new w(Integer.MAX_VALUE);

    /* renamed from: g  reason: collision with root package name */
    public static final w f45485g = new w(Integer.MIN_VALUE);

    /* renamed from: h  reason: collision with root package name */
    private static final o f45486h = k.a().f(p.g());
    private static final long serialVersionUID = 87525275727380862L;

    private w(int i10) {
        super(i10);
    }

    public static w o(int i10) {
        if (i10 == Integer.MIN_VALUE) {
            return f45485g;
        }
        if (i10 == Integer.MAX_VALUE) {
            return f45484f;
        }
        if (i10 == 0) {
            return f45480b;
        }
        if (i10 == 1) {
            return f45481c;
        }
        if (i10 == 2) {
            return f45482d;
        }
        if (i10 != 3) {
            return new w(i10);
        }
        return f45483e;
    }

    public static w p(s sVar, s sVar2) {
        return o(j.d(sVar, sVar2, i.k()));
    }

    private Object readResolve() {
        return o(m());
    }

    public p c() {
        return p.g();
    }

    public i l() {
        return i.k();
    }

    public int n() {
        return m();
    }

    @ToString
    public String toString() {
        return "PT" + String.valueOf(m()) + "S";
    }
}
