package po;

import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.f;
import org.joda.time.h;
import org.joda.time.j;
import org.joda.time.l;
import org.joda.time.m;
import org.joda.time.s;
import po.a;
import ro.e;

public final class n extends a {
    static final l X = new l(-12219292800000L);
    private static final ConcurrentHashMap<m, n> Y = new ConcurrentHashMap<>();
    private static final long serialVersionUID = -2545574827706931671L;
    private w P;
    /* access modifiers changed from: private */
    public t Q;
    private l R;
    private long S;
    /* access modifiers changed from: private */
    public long T;

    private class a extends ro.b {

        /* renamed from: b  reason: collision with root package name */
        final org.joda.time.c f45775b;

        /* renamed from: c  reason: collision with root package name */
        final org.joda.time.c f45776c;

        /* renamed from: d  reason: collision with root package name */
        final long f45777d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f45778e;

        /* renamed from: f  reason: collision with root package name */
        protected h f45779f;

        /* renamed from: g  reason: collision with root package name */
        protected h f45780g;

        a(n nVar, org.joda.time.c cVar, org.joda.time.c cVar2, long j10) {
            this(nVar, cVar, cVar2, j10, false);
        }

        public long C(long j10, int i10) {
            long j11;
            if (j10 >= this.f45777d) {
                j11 = this.f45776c.C(j10, i10);
                if (j11 < this.f45777d) {
                    if (n.this.T + j11 < this.f45777d) {
                        j11 = J(j11);
                    }
                    if (c(j11) != i10) {
                        throw new j(this.f45776c.s(), Integer.valueOf(i10), (Number) null, (Number) null);
                    }
                }
            } else {
                j11 = this.f45775b.C(j10, i10);
                if (j11 >= this.f45777d) {
                    if (j11 - n.this.T >= this.f45777d) {
                        j11 = K(j11);
                    }
                    if (c(j11) != i10) {
                        throw new j(this.f45775b.s(), Integer.valueOf(i10), (Number) null, (Number) null);
                    }
                }
            }
            return j11;
        }

        public long D(long j10, String str, Locale locale) {
            if (j10 >= this.f45777d) {
                long D = this.f45776c.D(j10, str, locale);
                if (D >= this.f45777d || n.this.T + D >= this.f45777d) {
                    return D;
                }
                return J(D);
            }
            long D2 = this.f45775b.D(j10, str, locale);
            if (D2 < this.f45777d || D2 - n.this.T < this.f45777d) {
                return D2;
            }
            return K(D2);
        }

        /* access modifiers changed from: protected */
        public long J(long j10) {
            if (this.f45778e) {
                return n.this.d0(j10);
            }
            return n.this.e0(j10);
        }

        /* access modifiers changed from: protected */
        public long K(long j10) {
            if (this.f45778e) {
                return n.this.f0(j10);
            }
            return n.this.g0(j10);
        }

        public long a(long j10, int i10) {
            return this.f45776c.a(j10, i10);
        }

        public long b(long j10, long j11) {
            return this.f45776c.b(j10, j11);
        }

        public int c(long j10) {
            if (j10 >= this.f45777d) {
                return this.f45776c.c(j10);
            }
            return this.f45775b.c(j10);
        }

        public String d(int i10, Locale locale) {
            return this.f45776c.d(i10, locale);
        }

        public String e(long j10, Locale locale) {
            if (j10 >= this.f45777d) {
                return this.f45776c.e(j10, locale);
            }
            return this.f45775b.e(j10, locale);
        }

        public String g(int i10, Locale locale) {
            return this.f45776c.g(i10, locale);
        }

        public String h(long j10, Locale locale) {
            if (j10 >= this.f45777d) {
                return this.f45776c.h(j10, locale);
            }
            return this.f45775b.h(j10, locale);
        }

        public int j(long j10, long j11) {
            return this.f45776c.j(j10, j11);
        }

        public long k(long j10, long j11) {
            return this.f45776c.k(j10, j11);
        }

        public h l() {
            return this.f45779f;
        }

        public h m() {
            return this.f45776c.m();
        }

        public int n(Locale locale) {
            return Math.max(this.f45775b.n(locale), this.f45776c.n(locale));
        }

        public int o() {
            return this.f45776c.o();
        }

        public int p() {
            return this.f45775b.p();
        }

        public h r() {
            return this.f45780g;
        }

        public boolean t(long j10) {
            if (j10 >= this.f45777d) {
                return this.f45776c.t(j10);
            }
            return this.f45775b.t(j10);
        }

        public boolean u() {
            return false;
        }

        public long x(long j10) {
            if (j10 >= this.f45777d) {
                return this.f45776c.x(j10);
            }
            long x10 = this.f45775b.x(j10);
            if (x10 < this.f45777d || x10 - n.this.T < this.f45777d) {
                return x10;
            }
            return K(x10);
        }

        public long y(long j10) {
            if (j10 < this.f45777d) {
                return this.f45775b.y(j10);
            }
            long y10 = this.f45776c.y(j10);
            if (y10 >= this.f45777d || n.this.T + y10 >= this.f45777d) {
                return y10;
            }
            return J(y10);
        }

        a(n nVar, org.joda.time.c cVar, org.joda.time.c cVar2, long j10, boolean z10) {
            this(cVar, cVar2, (h) null, j10, z10);
        }

        a(org.joda.time.c cVar, org.joda.time.c cVar2, h hVar, long j10, boolean z10) {
            super(cVar2.s());
            this.f45775b = cVar;
            this.f45776c = cVar2;
            this.f45777d = j10;
            this.f45778e = z10;
            this.f45779f = cVar2.l();
            if (hVar == null && (hVar = cVar2.r()) == null) {
                hVar = cVar.r();
            }
            this.f45780g = hVar;
        }
    }

    private final class b extends a {
        b(n nVar, org.joda.time.c cVar, org.joda.time.c cVar2, long j10) {
            this(cVar, cVar2, (h) null, j10, false);
        }

        public long a(long j10, int i10) {
            if (j10 >= this.f45777d) {
                long a10 = this.f45776c.a(j10, i10);
                if (a10 >= this.f45777d || n.this.T + a10 >= this.f45777d) {
                    return a10;
                }
                if (this.f45778e) {
                    if (n.this.Q.I().c(a10) <= 0) {
                        a10 = n.this.Q.I().a(a10, -1);
                    }
                } else if (n.this.Q.N().c(a10) <= 0) {
                    a10 = n.this.Q.N().a(a10, -1);
                }
                return J(a10);
            }
            long a11 = this.f45775b.a(j10, i10);
            if (a11 < this.f45777d || a11 - n.this.T < this.f45777d) {
                return a11;
            }
            return K(a11);
        }

        public long b(long j10, long j11) {
            if (j10 >= this.f45777d) {
                long b10 = this.f45776c.b(j10, j11);
                if (b10 >= this.f45777d || n.this.T + b10 >= this.f45777d) {
                    return b10;
                }
                if (this.f45778e) {
                    if (n.this.Q.I().c(b10) <= 0) {
                        b10 = n.this.Q.I().a(b10, -1);
                    }
                } else if (n.this.Q.N().c(b10) <= 0) {
                    b10 = n.this.Q.N().a(b10, -1);
                }
                return J(b10);
            }
            long b11 = this.f45775b.b(j10, j11);
            if (b11 < this.f45777d || b11 - n.this.T < this.f45777d) {
                return b11;
            }
            return K(b11);
        }

        public int j(long j10, long j11) {
            long j12 = this.f45777d;
            if (j10 >= j12) {
                if (j11 >= j12) {
                    return this.f45776c.j(j10, j11);
                }
                return this.f45775b.j(J(j10), j11);
            } else if (j11 < j12) {
                return this.f45775b.j(j10, j11);
            } else {
                return this.f45776c.j(K(j10), j11);
            }
        }

        public long k(long j10, long j11) {
            long j12 = this.f45777d;
            if (j10 >= j12) {
                if (j11 >= j12) {
                    return this.f45776c.k(j10, j11);
                }
                return this.f45775b.k(J(j10), j11);
            } else if (j11 < j12) {
                return this.f45775b.k(j10, j11);
            } else {
                return this.f45776c.k(K(j10), j11);
            }
        }

        b(n nVar, org.joda.time.c cVar, org.joda.time.c cVar2, h hVar, long j10) {
            this(cVar, cVar2, hVar, j10, false);
        }

        b(n nVar, org.joda.time.c cVar, org.joda.time.c cVar2, h hVar, h hVar2, long j10) {
            this(cVar, cVar2, hVar, j10, false);
            this.f45780g = hVar2;
        }

        b(org.joda.time.c cVar, org.joda.time.c cVar2, h hVar, long j10, boolean z10) {
            super(n.this, cVar, cVar2, j10, z10);
            this.f45779f = hVar == null ? new c(this.f45779f, this) : hVar;
        }
    }

    private static class c extends e {
        private static final long serialVersionUID = 4097975388007713084L;

        /* renamed from: c  reason: collision with root package name */
        private final b f45783c;

        c(h hVar, b bVar) {
            super(hVar, hVar.l());
            this.f45783c = bVar;
        }

        public long a(long j10, int i10) {
            return this.f45783c.a(j10, i10);
        }

        public long c(long j10, long j11) {
            return this.f45783c.b(j10, j11);
        }

        public int d(long j10, long j11) {
            return this.f45783c.j(j10, j11);
        }

        public long g(long j10, long j11) {
            return this.f45783c.k(j10, j11);
        }
    }

    private n(w wVar, t tVar, l lVar) {
        super((org.joda.time.a) null, new Object[]{wVar, tVar, lVar});
    }

    private static long X(long j10, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.v().C(aVar2.g().C(aVar2.G().C(aVar2.I().C(0, aVar.I().c(j10)), aVar.G().c(j10)), aVar.g().c(j10)), aVar.v().c(j10));
    }

    private static long Y(long j10, org.joda.time.a aVar, org.joda.time.a aVar2) {
        return aVar2.m(aVar.N().c(j10), aVar.A().c(j10), aVar.f().c(j10), aVar.v().c(j10));
    }

    public static n Z(f fVar, long j10, int i10) {
        l lVar;
        if (j10 == X.getMillis()) {
            lVar = null;
        } else {
            lVar = new l(j10);
        }
        return b0(fVar, lVar, i10);
    }

    public static n a0(f fVar, s sVar) {
        return b0(fVar, sVar, 4);
    }

    public static n b0(f fVar, s sVar, int i10) {
        l lVar;
        n nVar;
        f i11 = org.joda.time.e.i(fVar);
        if (sVar == null) {
            lVar = X;
        } else {
            lVar = sVar.toInstant();
            if (new m(lVar.getMillis(), t.N0(i11)).g() <= 0) {
                throw new IllegalArgumentException("Cutover too early. Must be on or after 0001-01-01.");
            }
        }
        m mVar = new m(i11, lVar, i10);
        ConcurrentHashMap<m, n> concurrentHashMap = Y;
        n nVar2 = concurrentHashMap.get(mVar);
        if (nVar2 != null) {
            return nVar2;
        }
        f fVar2 = f.f45274b;
        if (i11 == fVar2) {
            nVar = new n(w.P0(i11, i10), t.O0(i11, i10), lVar);
        } else {
            n b02 = b0(fVar2, lVar, i10);
            nVar = new n(y.X(b02, i11), b02.P, b02.Q, b02.R);
        }
        n putIfAbsent = concurrentHashMap.putIfAbsent(mVar, nVar);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        return nVar;
    }

    private Object readResolve() {
        return b0(o(), this.R, c0());
    }

    public org.joda.time.a L() {
        return M(f.f45274b);
    }

    public org.joda.time.a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        return b0(fVar, this.R, c0());
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        Object[] objArr = (Object[]) T();
        w wVar = (w) objArr[0];
        t tVar = (t) objArr[1];
        l lVar = (l) objArr[2];
        this.S = lVar.getMillis();
        this.P = wVar;
        this.Q = tVar;
        this.R = lVar;
        if (S() == null) {
            if (wVar.w0() == tVar.w0()) {
                long j10 = this.S;
                this.T = j10 - g0(j10);
                aVar.a(tVar);
                if (tVar.v().c(this.S) == 0) {
                    aVar.f45731m = new a(this, wVar.w(), aVar.f45731m, this.S);
                    aVar.f45732n = new a(this, wVar.v(), aVar.f45732n, this.S);
                    aVar.f45733o = new a(this, wVar.D(), aVar.f45733o, this.S);
                    aVar.f45734p = new a(this, wVar.C(), aVar.f45734p, this.S);
                    aVar.f45735q = new a(this, wVar.y(), aVar.f45735q, this.S);
                    aVar.f45736r = new a(this, wVar.x(), aVar.f45736r, this.S);
                    aVar.f45737s = new a(this, wVar.r(), aVar.f45737s, this.S);
                    aVar.f45739u = new a(this, wVar.s(), aVar.f45739u, this.S);
                    aVar.f45738t = new a(this, wVar.d(), aVar.f45738t, this.S);
                    aVar.f45740v = new a(this, wVar.e(), aVar.f45740v, this.S);
                    aVar.f45741w = new a(this, wVar.p(), aVar.f45741w, this.S);
                }
                aVar.I = new a(this, wVar.j(), aVar.I, this.S);
                b bVar = new b(this, wVar.N(), aVar.E, this.S);
                aVar.E = bVar;
                aVar.f45728j = bVar.l();
                aVar.F = new b(this, wVar.P(), aVar.F, aVar.f45728j, this.S);
                b bVar2 = new b(this, wVar.c(), aVar.H, this.S);
                aVar.H = bVar2;
                aVar.f45729k = bVar2.l();
                aVar.G = new b(this, wVar.O(), aVar.G, aVar.f45728j, aVar.f45729k, this.S);
                b bVar3 = new b(this, wVar.A(), aVar.D, (h) null, aVar.f45728j, this.S);
                aVar.D = bVar3;
                aVar.f45727i = bVar3.l();
                b bVar4 = new b(wVar.I(), aVar.B, (h) null, this.S, true);
                aVar.B = bVar4;
                aVar.f45726h = bVar4.l();
                aVar.C = new b(this, wVar.J(), aVar.C, aVar.f45726h, aVar.f45729k, this.S);
                aVar.f45744z = new a(wVar.h(), aVar.f45744z, aVar.f45728j, tVar.N().x(this.S), false);
                aVar.A = new a(wVar.G(), aVar.A, aVar.f45726h, tVar.I().x(this.S), true);
                a aVar2 = new a(this, wVar.f(), aVar.f45743y, this.S);
                aVar2.f45780g = aVar.f45727i;
                aVar.f45743y = aVar2;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public int c0() {
        return this.Q.w0();
    }

    /* access modifiers changed from: package-private */
    public long d0(long j10) {
        return X(j10, this.Q, this.P);
    }

    /* access modifiers changed from: package-private */
    public long e0(long j10) {
        return Y(j10, this.Q, this.P);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.S == nVar.S && c0() == nVar.c0() && o().equals(nVar.o())) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public long f0(long j10) {
        return X(j10, this.P, this.Q);
    }

    /* access modifiers changed from: package-private */
    public long g0(long j10) {
        return Y(j10, this.P, this.Q);
    }

    public int hashCode() {
        return 25025 + o().hashCode() + c0() + this.R.hashCode();
    }

    public long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.m(i10, i11, i12, i13);
        }
        long m10 = this.Q.m(i10, i11, i12, i13);
        if (m10 < this.S) {
            m10 = this.P.m(i10, i11, i12, i13);
            if (m10 >= this.S) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return m10;
    }

    public long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        long j10;
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.n(i10, i11, i12, i13, i14, i15, i16);
        }
        try {
            j10 = this.Q.n(i10, i11, i12, i13, i14, i15, i16);
            int i17 = i11;
            int i18 = i12;
        } catch (j e10) {
            if (i11 == 2 && i12 == 29) {
                j10 = this.Q.n(i10, i11, 28, i13, i14, i15, i16);
                if (j10 >= this.S) {
                    throw e10;
                }
            } else {
                throw e10;
            }
        }
        if (j10 < this.S) {
            j10 = this.P.n(i10, i11, i12, i13, i14, i15, i16);
            if (j10 >= this.S) {
                throw new IllegalArgumentException("Specified date does not exist");
            }
        }
        return j10;
    }

    public f o() {
        org.joda.time.a S2 = S();
        if (S2 != null) {
            return S2.o();
        }
        return f.f45274b;
    }

    public String toString() {
        org.joda.time.format.b bVar;
        StringBuffer stringBuffer = new StringBuffer(60);
        stringBuffer.append("GJChronology");
        stringBuffer.append('[');
        stringBuffer.append(o().n());
        if (this.S != X.getMillis()) {
            stringBuffer.append(",cutover=");
            if (L().h().w(this.S) == 0) {
                bVar = org.joda.time.format.j.a();
            } else {
                bVar = org.joda.time.format.j.b();
            }
            bVar.p(L()).l(stringBuffer, this.S);
        }
        if (c0() != 4) {
            stringBuffer.append(",mdfw=");
            stringBuffer.append(c0());
        }
        stringBuffer.append(']');
        return stringBuffer.toString();
    }

    private n(org.joda.time.a aVar, w wVar, t tVar, l lVar) {
        super(aVar, new Object[]{wVar, tVar, lVar});
    }
}
