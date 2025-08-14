package org.joda.time;

import java.io.Serializable;

public abstract class i implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    static final i f45431b = new a("eras", (byte) 1);

    /* renamed from: c  reason: collision with root package name */
    static final i f45432c = new a("centuries", (byte) 2);

    /* renamed from: d  reason: collision with root package name */
    static final i f45433d = new a("weekyears", (byte) 3);

    /* renamed from: e  reason: collision with root package name */
    static final i f45434e = new a("years", (byte) 4);

    /* renamed from: f  reason: collision with root package name */
    static final i f45435f = new a("months", (byte) 5);

    /* renamed from: g  reason: collision with root package name */
    static final i f45436g = new a("weeks", (byte) 6);

    /* renamed from: h  reason: collision with root package name */
    static final i f45437h = new a("days", (byte) 7);

    /* renamed from: i  reason: collision with root package name */
    static final i f45438i = new a("halfdays", (byte) 8);

    /* renamed from: j  reason: collision with root package name */
    static final i f45439j = new a("hours", (byte) 9);

    /* renamed from: k  reason: collision with root package name */
    static final i f45440k = new a("minutes", (byte) 10);

    /* renamed from: l  reason: collision with root package name */
    static final i f45441l = new a("seconds", (byte) 11);

    /* renamed from: m  reason: collision with root package name */
    static final i f45442m = new a("millis", (byte) 12);
    private static final long serialVersionUID = 8765135187319L;

    /* renamed from: a  reason: collision with root package name */
    private final String f45443a;

    private static class a extends i {
        private static final long serialVersionUID = 31156755687123L;

        /* renamed from: n  reason: collision with root package name */
        private final byte f45444n;

        a(String str, byte b10) {
            super(str);
            this.f45444n = b10;
        }

        private Object readResolve() {
            switch (this.f45444n) {
                case 1:
                    return i.f45431b;
                case 2:
                    return i.f45432c;
                case 3:
                    return i.f45433d;
                case 4:
                    return i.f45434e;
                case 5:
                    return i.f45435f;
                case 6:
                    return i.f45436g;
                case 7:
                    return i.f45437h;
                case 8:
                    return i.f45438i;
                case 9:
                    return i.f45439j;
                case 10:
                    return i.f45440k;
                case 11:
                    return i.f45441l;
                case 12:
                    return i.f45442m;
                default:
                    return this;
            }
        }

        public h d(a aVar) {
            a c10 = e.c(aVar);
            switch (this.f45444n) {
                case 1:
                    return c10.k();
                case 2:
                    return c10.b();
                case 3:
                    return c10.K();
                case 4:
                    return c10.Q();
                case 5:
                    return c10.B();
                case 6:
                    return c10.H();
                case 7:
                    return c10.i();
                case 8:
                    return c10.q();
                case 9:
                    return c10.t();
                case 10:
                    return c10.z();
                case 11:
                    return c10.E();
                case 12:
                    return c10.u();
                default:
                    throw new InternalError();
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a) || this.f45444n != ((a) obj).f45444n) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1 << this.f45444n;
        }
    }

    protected i(String str) {
        this.f45443a = str;
    }

    public static i a() {
        return f45432c;
    }

    public static i b() {
        return f45437h;
    }

    public static i c() {
        return f45431b;
    }

    public static i f() {
        return f45438i;
    }

    public static i g() {
        return f45439j;
    }

    public static i h() {
        return f45442m;
    }

    public static i i() {
        return f45440k;
    }

    public static i j() {
        return f45435f;
    }

    public static i k() {
        return f45441l;
    }

    public static i l() {
        return f45436g;
    }

    public static i m() {
        return f45433d;
    }

    public static i n() {
        return f45434e;
    }

    public abstract h d(a aVar);

    public String e() {
        return this.f45443a;
    }

    public String toString() {
        return e();
    }
}
