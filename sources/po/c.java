package po;

import java.util.Locale;
import org.joda.time.d;
import org.joda.time.f;
import org.joda.time.h;
import org.joda.time.i;
import po.a;
import ro.g;
import ro.j;
import ro.k;
import ro.l;
import ro.n;
import ro.o;
import ro.u;

abstract class c extends a {
    private static final h R;
    private static final h S;
    private static final h T;
    private static final h X;
    /* access modifiers changed from: private */
    public static final h Y;
    /* access modifiers changed from: private */
    public static final h Z;

    /* renamed from: a0  reason: collision with root package name */
    private static final h f45745a0 = new n(i.l(), 604800000);

    /* renamed from: f0  reason: collision with root package name */
    private static final org.joda.time.c f45746f0;

    /* renamed from: g0  reason: collision with root package name */
    private static final org.joda.time.c f45747g0;

    /* renamed from: h0  reason: collision with root package name */
    private static final org.joda.time.c f45748h0;

    /* renamed from: i0  reason: collision with root package name */
    private static final org.joda.time.c f45749i0;

    /* renamed from: j0  reason: collision with root package name */
    private static final org.joda.time.c f45750j0;

    /* renamed from: k0  reason: collision with root package name */
    private static final org.joda.time.c f45751k0;

    /* renamed from: l0  reason: collision with root package name */
    private static final org.joda.time.c f45752l0;

    /* renamed from: m0  reason: collision with root package name */
    private static final org.joda.time.c f45753m0;

    /* renamed from: n0  reason: collision with root package name */
    private static final org.joda.time.c f45754n0;

    /* renamed from: o0  reason: collision with root package name */
    private static final org.joda.time.c f45755o0;

    /* renamed from: p0  reason: collision with root package name */
    private static final org.joda.time.c f45756p0 = new a();
    private static final long serialVersionUID = 8283225332206808863L;
    private final transient b[] P = new b[1024];
    private final int Q;

    private static class a extends l {
        a() {
            super(d.H(), c.Y, c.Z);
        }

        public long D(long j10, String str, Locale locale) {
            return C(j10, q.h(locale).m(str));
        }

        public String g(int i10, Locale locale) {
            return q.h(locale).n(i10);
        }

        public int n(Locale locale) {
            return q.h(locale).k();
        }
    }

    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f45757a;

        /* renamed from: b  reason: collision with root package name */
        public final long f45758b;

        b(int i10, long j10) {
            this.f45757a = i10;
            this.f45758b = j10;
        }
    }

    static {
        h hVar = j.f46395a;
        R = hVar;
        n nVar = new n(i.k(), 1000);
        S = nVar;
        n nVar2 = new n(i.i(), 60000);
        T = nVar2;
        n nVar3 = new n(i.g(), 3600000);
        X = nVar3;
        n nVar4 = new n(i.f(), 43200000);
        Y = nVar4;
        n nVar5 = new n(i.b(), 86400000);
        Z = nVar5;
        f45746f0 = new l(d.L(), hVar, nVar);
        f45747g0 = new l(d.K(), hVar, nVar5);
        f45748h0 = new l(d.Q(), nVar, nVar2);
        f45749i0 = new l(d.P(), nVar, nVar5);
        f45750j0 = new l(d.N(), nVar2, nVar3);
        f45751k0 = new l(d.M(), nVar2, nVar5);
        l lVar = new l(d.I(), nVar3, nVar5);
        f45752l0 = lVar;
        l lVar2 = new l(d.J(), nVar3, nVar4);
        f45753m0 = lVar2;
        f45754n0 = new u(lVar, d.y());
        f45755o0 = new u(lVar2, d.z());
    }

    c(org.joda.time.a aVar, Object obj, int i10) {
        super(aVar, obj);
        if (i10 < 1 || i10 > 7) {
            throw new IllegalArgumentException("Invalid min days in first week: " + i10);
        }
        this.Q = i10;
    }

    private b G0(int i10) {
        int i11 = i10 & 1023;
        b bVar = this.P[i11];
        if (bVar != null && bVar.f45757a == i10) {
            return bVar;
        }
        b bVar2 = new b(i10, X(i10));
        this.P[i11] = bVar2;
        return bVar2;
    }

    private long d0(int i10, int i11, int i12, int i13) {
        long c02 = c0(i10, i11, i12);
        if (c02 == Long.MIN_VALUE) {
            c02 = c0(i10, i11, i12 + 1);
            i13 -= 86400000;
        }
        long j10 = ((long) i13) + c02;
        int i14 = (j10 > 0 ? 1 : (j10 == 0 ? 0 : -1));
        if (i14 < 0 && c02 > 0) {
            return Long.MAX_VALUE;
        }
        if (i14 <= 0 || c02 >= 0) {
            return j10;
        }
        return Long.MIN_VALUE;
    }

    /* access modifiers changed from: package-private */
    public int A0(long j10) {
        return B0(j10, E0(j10));
    }

    /* access modifiers changed from: package-private */
    public int B0(long j10, int i10) {
        long q02 = q0(i10);
        if (j10 < q02) {
            return C0(i10 - 1);
        }
        if (j10 >= q0(i10 + 1)) {
            return 1;
        }
        return ((int) ((j10 - q02) / 604800000)) + 1;
    }

    /* access modifiers changed from: package-private */
    public int C0(int i10) {
        return (int) ((q0(i10 + 1) - q0(i10)) / 604800000);
    }

    /* access modifiers changed from: package-private */
    public int D0(long j10) {
        int E0 = E0(j10);
        int B0 = B0(j10, E0);
        if (B0 == 1) {
            return E0(j10 + 604800000);
        }
        if (B0 > 51) {
            return E0(j10 - 1209600000);
        }
        return E0;
    }

    /* access modifiers changed from: package-private */
    public int E0(long j10) {
        long b02 = b0();
        long Y2 = (j10 >> 1) + Y();
        if (Y2 < 0) {
            Y2 = (Y2 - b02) + 1;
        }
        int i10 = (int) (Y2 / b02);
        long H0 = H0(i10);
        long j11 = j10 - H0;
        if (j11 < 0) {
            return i10 - 1;
        }
        long j12 = 31536000000L;
        if (j11 < 31536000000L) {
            return i10;
        }
        if (L0(i10)) {
            j12 = 31622400000L;
        }
        if (H0 + j12 <= j10) {
            return i10 + 1;
        }
        return i10;
    }

    /* access modifiers changed from: package-private */
    public abstract long F0(long j10, long j11);

    /* access modifiers changed from: package-private */
    public long H0(int i10) {
        return G0(i10).f45758b;
    }

    /* access modifiers changed from: package-private */
    public long I0(int i10, int i11, int i12) {
        return H0(i10) + z0(i10, i11) + (((long) (i12 - 1)) * 86400000);
    }

    /* access modifiers changed from: package-private */
    public long J0(int i10, int i11) {
        return H0(i10) + z0(i10, i11);
    }

    /* access modifiers changed from: package-private */
    public boolean K0(long j10) {
        return false;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean L0(int i10);

    /* access modifiers changed from: package-private */
    public abstract long M0(long j10, int i10);

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        aVar.f45719a = R;
        aVar.f45720b = S;
        aVar.f45721c = T;
        aVar.f45722d = X;
        aVar.f45723e = Y;
        aVar.f45724f = Z;
        aVar.f45725g = f45745a0;
        aVar.f45731m = f45746f0;
        aVar.f45732n = f45747g0;
        aVar.f45733o = f45748h0;
        aVar.f45734p = f45749i0;
        aVar.f45735q = f45750j0;
        aVar.f45736r = f45751k0;
        aVar.f45737s = f45752l0;
        aVar.f45739u = f45753m0;
        aVar.f45738t = f45754n0;
        aVar.f45740v = f45755o0;
        aVar.f45741w = f45756p0;
        k kVar = new k(this);
        aVar.E = kVar;
        s sVar = new s(kVar, this);
        aVar.F = sVar;
        g gVar = new g(new k(sVar, 99), d.x(), 100);
        aVar.H = gVar;
        aVar.f45729k = gVar.l();
        aVar.G = new k(new o((g) aVar.H), d.V(), 1);
        aVar.I = new p(this);
        aVar.f45742x = new o(this, aVar.f45724f);
        aVar.f45743y = new d(this, aVar.f45724f);
        aVar.f45744z = new e(this, aVar.f45724f);
        aVar.D = new r(this);
        aVar.B = new j(this);
        aVar.A = new i(this, aVar.f45725g);
        aVar.C = new k(new o(aVar.B, aVar.f45729k, d.T(), 100), d.T(), 1);
        aVar.f45728j = aVar.E.l();
        aVar.f45727i = aVar.D.l();
        aVar.f45726h = aVar.B.l();
    }

    /* access modifiers changed from: package-private */
    public abstract long X(int i10);

    /* access modifiers changed from: package-private */
    public abstract long Y();

    /* access modifiers changed from: package-private */
    public abstract long Z();

    /* access modifiers changed from: package-private */
    public abstract long a0();

    /* access modifiers changed from: package-private */
    public abstract long b0();

    /* access modifiers changed from: package-private */
    public long c0(int i10, int i11, int i12) {
        ro.h.i(d.U(), i10, v0() - 1, t0() + 1);
        ro.h.i(d.O(), i11, 1, s0(i10));
        int p02 = p0(i10, i11);
        if (i12 < 1 || i12 > p02) {
            d A = d.A();
            Integer valueOf = Integer.valueOf(i12);
            Integer valueOf2 = Integer.valueOf(p02);
            throw new org.joda.time.j(A, valueOf, 1, valueOf2, "year: " + i10 + " month: " + i11);
        }
        long I0 = I0(i10, i11, i12);
        int i13 = (I0 > 0 ? 1 : (I0 == 0 ? 0 : -1));
        if (i13 < 0 && i10 == t0() + 1) {
            return Long.MAX_VALUE;
        }
        if (i13 <= 0 || i10 != v0() - 1) {
            return I0;
        }
        return Long.MIN_VALUE;
    }

    /* access modifiers changed from: package-private */
    public int e0(long j10) {
        int E0 = E0(j10);
        return g0(j10, E0, y0(j10, E0));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (w0() != cVar.w0() || !o().equals(cVar.o())) {
            return false;
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    public int f0(long j10, int i10) {
        return g0(j10, i10, y0(j10, i10));
    }

    /* access modifiers changed from: package-private */
    public int g0(long j10, int i10, int i11) {
        return ((int) ((j10 - (H0(i10) + z0(i10, i11))) / 86400000)) + 1;
    }

    /* access modifiers changed from: package-private */
    public int h0(long j10) {
        long j11;
        if (j10 >= 0) {
            j11 = j10 / 86400000;
        } else {
            j11 = (j10 - 86399999) / 86400000;
            if (j11 < -3) {
                return ((int) ((j11 + 4) % 7)) + 7;
            }
        }
        return ((int) ((j11 + 3) % 7)) + 1;
    }

    public int hashCode() {
        return (getClass().getName().hashCode() * 11) + o().hashCode() + w0();
    }

    /* access modifiers changed from: package-private */
    public int i0(long j10) {
        return j0(j10, E0(j10));
    }

    /* access modifiers changed from: package-private */
    public int j0(long j10, int i10) {
        return ((int) ((j10 - H0(i10)) / 86400000)) + 1;
    }

    /* access modifiers changed from: package-private */
    public int k0() {
        return 31;
    }

    /* access modifiers changed from: package-private */
    public int l0(long j10) {
        int E0 = E0(j10);
        return p0(E0, y0(j10, E0));
    }

    public long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.m(i10, i11, i12, i13);
        }
        ro.h.i(d.K(), i13, 0, 86399999);
        return d0(i10, i11, i12, i13);
    }

    /* access modifiers changed from: package-private */
    public int m0(long j10, int i10) {
        return l0(j10);
    }

    public long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.n(i10, i11, i12, i13, i14, i15, i16);
        }
        ro.h.i(d.I(), i13, 0, 23);
        ro.h.i(d.N(), i14, 0, 59);
        ro.h.i(d.Q(), i15, 0, 59);
        ro.h.i(d.L(), i16, 0, 999);
        return d0(i10, i11, i12, (int) ((((long) i13) * 3600000) + (((long) i14) * 60000) + (((long) i15) * 1000) + ((long) i16)));
    }

    /* access modifiers changed from: package-private */
    public int n0(int i10) {
        return L0(i10) ? 366 : 365;
    }

    public f o() {
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.o();
        }
        return f.f45274b;
    }

    /* access modifiers changed from: package-private */
    public int o0() {
        return 366;
    }

    /* access modifiers changed from: package-private */
    public abstract int p0(int i10, int i11);

    /* access modifiers changed from: package-private */
    public long q0(int i10) {
        long H0 = H0(i10);
        int h02 = h0(H0);
        if (h02 > 8 - this.Q) {
            return H0 + (((long) (8 - h02)) * 86400000);
        }
        return H0 - (((long) (h02 - 1)) * 86400000);
    }

    /* access modifiers changed from: package-private */
    public int r0() {
        return 12;
    }

    /* access modifiers changed from: package-private */
    public int s0(int i10) {
        return r0();
    }

    /* access modifiers changed from: package-private */
    public abstract int t0();

    public String toString() {
        StringBuilder sb2 = new StringBuilder(60);
        String name = getClass().getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            name = name.substring(lastIndexOf + 1);
        }
        sb2.append(name);
        sb2.append('[');
        f o10 = o();
        if (o10 != null) {
            sb2.append(o10.n());
        }
        if (w0() != 4) {
            sb2.append(",mdfw=");
            sb2.append(w0());
        }
        sb2.append(']');
        return sb2.toString();
    }

    /* access modifiers changed from: package-private */
    public int u0(long j10) {
        if (j10 >= 0) {
            return (int) (j10 % 86400000);
        }
        return ((int) ((j10 + 1) % 86400000)) + 86399999;
    }

    /* access modifiers changed from: package-private */
    public abstract int v0();

    public int w0() {
        return this.Q;
    }

    /* access modifiers changed from: package-private */
    public int x0(long j10) {
        return y0(j10, E0(j10));
    }

    /* access modifiers changed from: package-private */
    public abstract int y0(long j10, int i10);

    /* access modifiers changed from: package-private */
    public abstract long z0(int i10, int i11);
}
