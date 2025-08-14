package org.joda.time;

import com.google.common.base.Ascii;
import java.io.Serializable;

public abstract class d implements Serializable {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static final d f45245b = new a("era", (byte) 1, i.c(), (i) null);
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public static final d f45246c = new a("yearOfEra", (byte) 2, i.n(), i.c());
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static final d f45247d = new a("centuryOfEra", (byte) 3, i.a(), i.c());
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public static final d f45248e = new a("yearOfCentury", (byte) 4, i.n(), i.a());
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public static final d f45249f = new a("year", (byte) 5, i.n(), (i) null);
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final d f45250g = new a("dayOfYear", (byte) 6, i.b(), i.n());
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public static final d f45251h = new a("monthOfYear", (byte) 7, i.j(), i.n());
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public static final d f45252i = new a("dayOfMonth", (byte) 8, i.b(), i.j());
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public static final d f45253j = new a("weekyearOfCentury", (byte) 9, i.m(), i.a());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public static final d f45254k = new a("weekyear", (byte) 10, i.m(), (i) null);
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public static final d f45255l = new a("weekOfWeekyear", (byte) 11, i.l(), i.m());
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public static final d f45256m = new a("dayOfWeek", (byte) 12, i.b(), i.l());
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public static final d f45257n = new a("halfdayOfDay", (byte) 13, i.f(), i.b());
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public static final d f45258o = new a("hourOfHalfday", (byte) 14, i.g(), i.f());
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public static final d f45259p = new a("clockhourOfHalfday", (byte) 15, i.g(), i.f());
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public static final d f45260q = new a("clockhourOfDay", (byte) 16, i.g(), i.b());
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public static final d f45261r = new a("hourOfDay", (byte) 17, i.g(), i.b());
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public static final d f45262s = new a("minuteOfDay", Ascii.DC2, i.i(), i.b());
    private static final long serialVersionUID = -42615285973990L;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public static final d f45263t = new a("minuteOfHour", (byte) 19, i.i(), i.g());
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public static final d f45264u = new a("secondOfDay", Ascii.DC4, i.k(), i.b());
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public static final d f45265v = new a("secondOfMinute", Ascii.NAK, i.k(), i.i());
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public static final d f45266w = new a("millisOfDay", Ascii.SYN, i.h(), i.b());
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public static final d f45267x = new a("millisOfSecond", Ascii.ETB, i.h(), i.k());

    /* renamed from: a  reason: collision with root package name */
    private final String f45268a;

    private static class a extends d {
        private static final long serialVersionUID = -9937958251642L;
        private final transient i A;

        /* renamed from: y  reason: collision with root package name */
        private final byte f45269y;

        /* renamed from: z  reason: collision with root package name */
        private final transient i f45270z;

        a(String str, byte b10, i iVar, i iVar2) {
            super(str);
            this.f45269y = b10;
            this.f45270z = iVar;
            this.A = iVar2;
        }

        private Object readResolve() {
            switch (this.f45269y) {
                case 1:
                    return d.f45245b;
                case 2:
                    return d.f45246c;
                case 3:
                    return d.f45247d;
                case 4:
                    return d.f45248e;
                case 5:
                    return d.f45249f;
                case 6:
                    return d.f45250g;
                case 7:
                    return d.f45251h;
                case 8:
                    return d.f45252i;
                case 9:
                    return d.f45253j;
                case 10:
                    return d.f45254k;
                case 11:
                    return d.f45255l;
                case 12:
                    return d.f45256m;
                case 13:
                    return d.f45257n;
                case 14:
                    return d.f45258o;
                case 15:
                    return d.f45259p;
                case 16:
                    return d.f45260q;
                case 17:
                    return d.f45261r;
                case 18:
                    return d.f45262s;
                case 19:
                    return d.f45263t;
                case 20:
                    return d.f45264u;
                case 21:
                    return d.f45265v;
                case 22:
                    return d.f45266w;
                case 23:
                    return d.f45267x;
                default:
                    return this;
            }
        }

        public i E() {
            return this.f45270z;
        }

        public c F(a aVar) {
            a c10 = e.c(aVar);
            switch (this.f45269y) {
                case 1:
                    return c10.j();
                case 2:
                    return c10.P();
                case 3:
                    return c10.c();
                case 4:
                    return c10.O();
                case 5:
                    return c10.N();
                case 6:
                    return c10.h();
                case 7:
                    return c10.A();
                case 8:
                    return c10.f();
                case 9:
                    return c10.J();
                case 10:
                    return c10.I();
                case 11:
                    return c10.G();
                case 12:
                    return c10.g();
                case 13:
                    return c10.p();
                case 14:
                    return c10.s();
                case 15:
                    return c10.e();
                case 16:
                    return c10.d();
                case 17:
                    return c10.r();
                case 18:
                    return c10.x();
                case 19:
                    return c10.y();
                case 20:
                    return c10.C();
                case 21:
                    return c10.D();
                case 22:
                    return c10.v();
                case 23:
                    return c10.w();
                default:
                    throw new InternalError();
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f45269y != ((a) obj).f45269y) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1 << this.f45269y;
        }
    }

    protected d(String str) {
        this.f45268a = str;
    }

    public static d A() {
        return f45252i;
    }

    public static d B() {
        return f45256m;
    }

    public static d C() {
        return f45250g;
    }

    public static d D() {
        return f45245b;
    }

    public static d H() {
        return f45257n;
    }

    public static d I() {
        return f45261r;
    }

    public static d J() {
        return f45258o;
    }

    public static d K() {
        return f45266w;
    }

    public static d L() {
        return f45267x;
    }

    public static d M() {
        return f45262s;
    }

    public static d N() {
        return f45263t;
    }

    public static d O() {
        return f45251h;
    }

    public static d P() {
        return f45264u;
    }

    public static d Q() {
        return f45265v;
    }

    public static d R() {
        return f45255l;
    }

    public static d S() {
        return f45254k;
    }

    public static d T() {
        return f45253j;
    }

    public static d U() {
        return f45249f;
    }

    public static d V() {
        return f45248e;
    }

    public static d W() {
        return f45246c;
    }

    public static d x() {
        return f45247d;
    }

    public static d y() {
        return f45260q;
    }

    public static d z() {
        return f45259p;
    }

    public abstract i E();

    public abstract c F(a aVar);

    public String G() {
        return this.f45268a;
    }

    public String toString() {
        return G();
    }
}
