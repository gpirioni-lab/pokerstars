package po;

import java.util.HashMap;
import java.util.Locale;
import org.joda.time.c;
import org.joda.time.f;
import org.joda.time.h;
import org.joda.time.j;
import org.joda.time.k;
import po.a;

public final class y extends a {
    private static final long serialVersionUID = -1079258847191166848L;

    static final class a extends ro.b {

        /* renamed from: b  reason: collision with root package name */
        final c f45816b;

        /* renamed from: c  reason: collision with root package name */
        final f f45817c;

        /* renamed from: d  reason: collision with root package name */
        final h f45818d;

        /* renamed from: e  reason: collision with root package name */
        final boolean f45819e;

        /* renamed from: f  reason: collision with root package name */
        final h f45820f;

        /* renamed from: g  reason: collision with root package name */
        final h f45821g;

        a(c cVar, f fVar, h hVar, h hVar2, h hVar3) {
            super(cVar.s());
            if (cVar.v()) {
                this.f45816b = cVar;
                this.f45817c = fVar;
                this.f45818d = hVar;
                this.f45819e = y.Z(hVar);
                this.f45820f = hVar2;
                this.f45821g = hVar3;
                return;
            }
            throw new IllegalArgumentException();
        }

        private int J(long j10) {
            int s10 = this.f45817c.s(j10);
            long j11 = (long) s10;
            if (((j10 + j11) ^ j10) >= 0 || (j10 ^ j11) < 0) {
                return s10;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        public long C(long j10, int i10) {
            long C = this.f45816b.C(this.f45817c.e(j10), i10);
            long c10 = this.f45817c.c(C, false, j10);
            if (c(c10) == i10) {
                return c10;
            }
            k kVar = new k(C, this.f45817c.n());
            j jVar = new j(this.f45816b.s(), Integer.valueOf(i10), kVar.getMessage());
            jVar.initCause(kVar);
            throw jVar;
        }

        public long D(long j10, String str, Locale locale) {
            return this.f45817c.c(this.f45816b.D(this.f45817c.e(j10), str, locale), false, j10);
        }

        public long a(long j10, int i10) {
            if (this.f45819e) {
                long J = (long) J(j10);
                return this.f45816b.a(j10 + J, i10) - J;
            }
            return this.f45817c.c(this.f45816b.a(this.f45817c.e(j10), i10), false, j10);
        }

        public long b(long j10, long j11) {
            if (this.f45819e) {
                long J = (long) J(j10);
                return this.f45816b.b(j10 + J, j11) - J;
            }
            return this.f45817c.c(this.f45816b.b(this.f45817c.e(j10), j11), false, j10);
        }

        public int c(long j10) {
            return this.f45816b.c(this.f45817c.e(j10));
        }

        public String d(int i10, Locale locale) {
            return this.f45816b.d(i10, locale);
        }

        public String e(long j10, Locale locale) {
            return this.f45816b.e(this.f45817c.e(j10), locale);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f45816b.equals(aVar.f45816b) || !this.f45817c.equals(aVar.f45817c) || !this.f45818d.equals(aVar.f45818d) || !this.f45820f.equals(aVar.f45820f)) {
                return false;
            }
            return true;
        }

        public String g(int i10, Locale locale) {
            return this.f45816b.g(i10, locale);
        }

        public String h(long j10, Locale locale) {
            return this.f45816b.h(this.f45817c.e(j10), locale);
        }

        public int hashCode() {
            return this.f45816b.hashCode() ^ this.f45817c.hashCode();
        }

        public int j(long j10, long j11) {
            int i10;
            int J = J(j11);
            c cVar = this.f45816b;
            if (this.f45819e) {
                i10 = J;
            } else {
                i10 = J(j10);
            }
            return cVar.j(j10 + ((long) i10), j11 + ((long) J));
        }

        public long k(long j10, long j11) {
            int i10;
            int J = J(j11);
            c cVar = this.f45816b;
            if (this.f45819e) {
                i10 = J;
            } else {
                i10 = J(j10);
            }
            return cVar.k(j10 + ((long) i10), j11 + ((long) J));
        }

        public final h l() {
            return this.f45818d;
        }

        public final h m() {
            return this.f45821g;
        }

        public int n(Locale locale) {
            return this.f45816b.n(locale);
        }

        public int o() {
            return this.f45816b.o();
        }

        public int p() {
            return this.f45816b.p();
        }

        public final h r() {
            return this.f45820f;
        }

        public boolean t(long j10) {
            return this.f45816b.t(this.f45817c.e(j10));
        }

        public boolean u() {
            return this.f45816b.u();
        }

        public long w(long j10) {
            return this.f45816b.w(this.f45817c.e(j10));
        }

        public long x(long j10) {
            if (this.f45819e) {
                long J = (long) J(j10);
                return this.f45816b.x(j10 + J) - J;
            }
            return this.f45817c.c(this.f45816b.x(this.f45817c.e(j10)), false, j10);
        }

        public long y(long j10) {
            if (this.f45819e) {
                long J = (long) J(j10);
                return this.f45816b.y(j10 + J) - J;
            }
            return this.f45817c.c(this.f45816b.y(this.f45817c.e(j10)), false, j10);
        }
    }

    static class b extends ro.c {
        private static final long serialVersionUID = -485345310999208286L;

        /* renamed from: b  reason: collision with root package name */
        final h f45822b;

        /* renamed from: c  reason: collision with root package name */
        final boolean f45823c;

        /* renamed from: d  reason: collision with root package name */
        final f f45824d;

        b(h hVar, f fVar) {
            super(hVar.l());
            if (hVar.o()) {
                this.f45822b = hVar;
                this.f45823c = y.Z(hVar);
                this.f45824d = fVar;
                return;
            }
            throw new IllegalArgumentException();
        }

        private int t(long j10) {
            int u10 = this.f45824d.u(j10);
            long j11 = (long) u10;
            if (((j10 - j11) ^ j10) >= 0 || (j10 ^ j11) >= 0) {
                return u10;
            }
            throw new ArithmeticException("Subtracting time zone offset caused overflow");
        }

        private int u(long j10) {
            int s10 = this.f45824d.s(j10);
            long j11 = (long) s10;
            if (((j10 + j11) ^ j10) >= 0 || (j10 ^ j11) < 0) {
                return s10;
            }
            throw new ArithmeticException("Adding time zone offset caused overflow");
        }

        public long a(long j10, int i10) {
            int u10 = u(j10);
            long a10 = this.f45822b.a(j10 + ((long) u10), i10);
            if (!this.f45823c) {
                u10 = t(a10);
            }
            return a10 - ((long) u10);
        }

        public long c(long j10, long j11) {
            int u10 = u(j10);
            long c10 = this.f45822b.c(j10 + ((long) u10), j11);
            if (!this.f45823c) {
                u10 = t(c10);
            }
            return c10 - ((long) u10);
        }

        public int d(long j10, long j11) {
            int i10;
            int u10 = u(j11);
            h hVar = this.f45822b;
            if (this.f45823c) {
                i10 = u10;
            } else {
                i10 = u(j10);
            }
            return hVar.d(j10 + ((long) i10), j11 + ((long) u10));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!this.f45822b.equals(bVar.f45822b) || !this.f45824d.equals(bVar.f45824d)) {
                return false;
            }
            return true;
        }

        public long g(long j10, long j11) {
            int i10;
            int u10 = u(j11);
            h hVar = this.f45822b;
            if (this.f45823c) {
                i10 = u10;
            } else {
                i10 = u(j10);
            }
            return hVar.g(j10 + ((long) i10), j11 + ((long) u10));
        }

        public int hashCode() {
            return this.f45822b.hashCode() ^ this.f45824d.hashCode();
        }

        public long m() {
            return this.f45822b.m();
        }

        public boolean n() {
            return this.f45823c ? this.f45822b.n() : this.f45822b.n() && this.f45824d.y();
        }
    }

    private y(org.joda.time.a aVar, f fVar) {
        super(aVar, fVar);
    }

    private c V(c cVar, HashMap<Object, Object> hashMap) {
        if (cVar == null || !cVar.v()) {
            return cVar;
        }
        if (hashMap.containsKey(cVar)) {
            return (c) hashMap.get(cVar);
        }
        a aVar = new a(cVar, o(), W(cVar.l(), hashMap), W(cVar.r(), hashMap), W(cVar.m(), hashMap));
        hashMap.put(cVar, aVar);
        return aVar;
    }

    private h W(h hVar, HashMap<Object, Object> hashMap) {
        if (hVar == null || !hVar.o()) {
            return hVar;
        }
        if (hashMap.containsKey(hVar)) {
            return (h) hashMap.get(hVar);
        }
        b bVar = new b(hVar, o());
        hashMap.put(hVar, bVar);
        return bVar;
    }

    public static y X(org.joda.time.a aVar, f fVar) {
        if (aVar != null) {
            org.joda.time.a L = aVar.L();
            if (L == null) {
                throw new IllegalArgumentException("UTC chronology must not be null");
            } else if (fVar != null) {
                return new y(L, fVar);
            } else {
                throw new IllegalArgumentException("DateTimeZone must not be null");
            }
        } else {
            throw new IllegalArgumentException("Must supply a chronology");
        }
    }

    private long Y(long j10) {
        if (j10 == Long.MAX_VALUE) {
            return Long.MAX_VALUE;
        }
        if (j10 == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        f o10 = o();
        int u10 = o10.u(j10);
        long j11 = j10 - ((long) u10);
        if (j10 > 604800000 && j11 < 0) {
            return Long.MAX_VALUE;
        }
        if (j10 < -604800000 && j11 > 0) {
            return Long.MIN_VALUE;
        }
        if (u10 == o10.s(j11)) {
            return j11;
        }
        throw new k(j10, o10.n());
    }

    static boolean Z(h hVar) {
        return hVar != null && hVar.m() < 43200000;
    }

    public org.joda.time.a L() {
        return S();
    }

    public org.joda.time.a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == T()) {
            return this;
        }
        if (fVar == f.f45274b) {
            return S();
        }
        return new y(S(), fVar);
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        HashMap hashMap = new HashMap();
        aVar.f45730l = W(aVar.f45730l, hashMap);
        aVar.f45729k = W(aVar.f45729k, hashMap);
        aVar.f45728j = W(aVar.f45728j, hashMap);
        aVar.f45727i = W(aVar.f45727i, hashMap);
        aVar.f45726h = W(aVar.f45726h, hashMap);
        aVar.f45725g = W(aVar.f45725g, hashMap);
        aVar.f45724f = W(aVar.f45724f, hashMap);
        aVar.f45723e = W(aVar.f45723e, hashMap);
        aVar.f45722d = W(aVar.f45722d, hashMap);
        aVar.f45721c = W(aVar.f45721c, hashMap);
        aVar.f45720b = W(aVar.f45720b, hashMap);
        aVar.f45719a = W(aVar.f45719a, hashMap);
        aVar.E = V(aVar.E, hashMap);
        aVar.F = V(aVar.F, hashMap);
        aVar.G = V(aVar.G, hashMap);
        aVar.H = V(aVar.H, hashMap);
        aVar.I = V(aVar.I, hashMap);
        aVar.f45742x = V(aVar.f45742x, hashMap);
        aVar.f45743y = V(aVar.f45743y, hashMap);
        aVar.f45744z = V(aVar.f45744z, hashMap);
        aVar.D = V(aVar.D, hashMap);
        aVar.A = V(aVar.A, hashMap);
        aVar.B = V(aVar.B, hashMap);
        aVar.C = V(aVar.C, hashMap);
        aVar.f45731m = V(aVar.f45731m, hashMap);
        aVar.f45732n = V(aVar.f45732n, hashMap);
        aVar.f45733o = V(aVar.f45733o, hashMap);
        aVar.f45734p = V(aVar.f45734p, hashMap);
        aVar.f45735q = V(aVar.f45735q, hashMap);
        aVar.f45736r = V(aVar.f45736r, hashMap);
        aVar.f45737s = V(aVar.f45737s, hashMap);
        aVar.f45739u = V(aVar.f45739u, hashMap);
        aVar.f45738t = V(aVar.f45738t, hashMap);
        aVar.f45740v = V(aVar.f45740v, hashMap);
        aVar.f45741w = V(aVar.f45741w, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (!S().equals(yVar.S()) || !o().equals(yVar.o())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (o().hashCode() * 11) + 326565 + (S().hashCode() * 7);
    }

    public long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        return Y(S().m(i10, i11, i12, i13));
    }

    public long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        return Y(S().n(i10, i11, i12, i13, i14, i15, i16));
    }

    public f o() {
        return (f) T();
    }

    public String toString() {
        return "ZonedChronology[" + S() + ", " + o().n() + ']';
    }
}
