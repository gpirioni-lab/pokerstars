package po;

import java.util.HashMap;
import java.util.Locale;
import org.joda.time.f;
import org.joda.time.format.j;
import org.joda.time.h;
import org.joda.time.n;
import org.joda.time.q;
import po.a;
import ro.d;
import ro.e;

public final class x extends a {
    private static final long serialVersionUID = 7670866536893052522L;
    final org.joda.time.b P;
    final org.joda.time.b Q;
    private transient x R;

    private class a extends d {

        /* renamed from: c  reason: collision with root package name */
        private final h f45809c;

        /* renamed from: d  reason: collision with root package name */
        private final h f45810d;

        /* renamed from: e  reason: collision with root package name */
        private final h f45811e;

        a(org.joda.time.c cVar, h hVar, h hVar2, h hVar3) {
            super(cVar, cVar.s());
            this.f45809c = hVar;
            this.f45810d = hVar2;
            this.f45811e = hVar3;
        }

        public long A(long j10) {
            x.this.V(j10, (String) null);
            long A = J().A(j10);
            x.this.V(A, "resulting");
            return A;
        }

        public long B(long j10) {
            x.this.V(j10, (String) null);
            long B = J().B(j10);
            x.this.V(B, "resulting");
            return B;
        }

        public long C(long j10, int i10) {
            x.this.V(j10, (String) null);
            long C = J().C(j10, i10);
            x.this.V(C, "resulting");
            return C;
        }

        public long D(long j10, String str, Locale locale) {
            x.this.V(j10, (String) null);
            long D = J().D(j10, str, locale);
            x.this.V(D, "resulting");
            return D;
        }

        public long a(long j10, int i10) {
            x.this.V(j10, (String) null);
            long a10 = J().a(j10, i10);
            x.this.V(a10, "resulting");
            return a10;
        }

        public long b(long j10, long j11) {
            x.this.V(j10, (String) null);
            long b10 = J().b(j10, j11);
            x.this.V(b10, "resulting");
            return b10;
        }

        public int c(long j10) {
            x.this.V(j10, (String) null);
            return J().c(j10);
        }

        public String e(long j10, Locale locale) {
            x.this.V(j10, (String) null);
            return J().e(j10, locale);
        }

        public String h(long j10, Locale locale) {
            x.this.V(j10, (String) null);
            return J().h(j10, locale);
        }

        public int j(long j10, long j11) {
            x.this.V(j10, "minuend");
            x.this.V(j11, "subtrahend");
            return J().j(j10, j11);
        }

        public long k(long j10, long j11) {
            x.this.V(j10, "minuend");
            x.this.V(j11, "subtrahend");
            return J().k(j10, j11);
        }

        public final h l() {
            return this.f45809c;
        }

        public final h m() {
            return this.f45811e;
        }

        public int n(Locale locale) {
            return J().n(locale);
        }

        public final h r() {
            return this.f45810d;
        }

        public boolean t(long j10) {
            x.this.V(j10, (String) null);
            return J().t(j10);
        }

        public long w(long j10) {
            x.this.V(j10, (String) null);
            long w10 = J().w(j10);
            x.this.V(w10, "resulting");
            return w10;
        }

        public long x(long j10) {
            x.this.V(j10, (String) null);
            long x10 = J().x(j10);
            x.this.V(x10, "resulting");
            return x10;
        }

        public long y(long j10) {
            x.this.V(j10, (String) null);
            long y10 = J().y(j10);
            x.this.V(y10, "resulting");
            return y10;
        }

        public long z(long j10) {
            x.this.V(j10, (String) null);
            long z10 = J().z(j10);
            x.this.V(z10, "resulting");
            return z10;
        }
    }

    private class b extends e {
        private static final long serialVersionUID = 8049297699408782284L;

        b(h hVar) {
            super(hVar, hVar.l());
        }

        public long a(long j10, int i10) {
            x.this.V(j10, (String) null);
            long a10 = t().a(j10, i10);
            x.this.V(a10, "resulting");
            return a10;
        }

        public long c(long j10, long j11) {
            x.this.V(j10, (String) null);
            long c10 = t().c(j10, j11);
            x.this.V(c10, "resulting");
            return c10;
        }

        public int d(long j10, long j11) {
            x.this.V(j10, "minuend");
            x.this.V(j11, "subtrahend");
            return t().d(j10, j11);
        }

        public long g(long j10, long j11) {
            x.this.V(j10, "minuend");
            x.this.V(j11, "subtrahend");
            return t().g(j10, j11);
        }
    }

    private class c extends IllegalArgumentException {
        private static final long serialVersionUID = -5924689995607498581L;

        /* renamed from: a  reason: collision with root package name */
        private final boolean f45814a;

        c(String str, boolean z10) {
            super(str);
            this.f45814a = z10;
        }

        public String getMessage() {
            StringBuffer stringBuffer = new StringBuffer(85);
            stringBuffer.append("The");
            String message = super.getMessage();
            if (message != null) {
                stringBuffer.append(' ');
                stringBuffer.append(message);
            }
            stringBuffer.append(" instant is ");
            org.joda.time.format.b p10 = j.b().p(x.this.S());
            if (this.f45814a) {
                stringBuffer.append("below the supported minimum of ");
                p10.l(stringBuffer, x.this.Z().getMillis());
            } else {
                stringBuffer.append("above the supported maximum of ");
                p10.l(stringBuffer, x.this.a0().getMillis());
            }
            stringBuffer.append(" (");
            stringBuffer.append(x.this.S());
            stringBuffer.append(')');
            return stringBuffer.toString();
        }

        public String toString() {
            return "IllegalArgumentException: " + getMessage();
        }
    }

    private x(org.joda.time.a aVar, org.joda.time.b bVar, org.joda.time.b bVar2) {
        super(aVar, (Object) null);
        this.P = bVar;
        this.Q = bVar2;
    }

    private org.joda.time.c W(org.joda.time.c cVar, HashMap<Object, Object> hashMap) {
        if (cVar == null || !cVar.v()) {
            return cVar;
        }
        if (hashMap.containsKey(cVar)) {
            return (org.joda.time.c) hashMap.get(cVar);
        }
        a aVar = new a(cVar, X(cVar.l(), hashMap), X(cVar.r(), hashMap), X(cVar.m(), hashMap));
        hashMap.put(cVar, aVar);
        return aVar;
    }

    private h X(h hVar, HashMap<Object, Object> hashMap) {
        if (hVar == null || !hVar.o()) {
            return hVar;
        }
        if (hashMap.containsKey(hVar)) {
            return (h) hashMap.get(hVar);
        }
        b bVar = new b(hVar);
        hashMap.put(hVar, bVar);
        return bVar;
    }

    public static x Y(org.joda.time.a aVar, q qVar, q qVar2) {
        org.joda.time.b bVar;
        if (aVar != null) {
            org.joda.time.b bVar2 = null;
            if (qVar == null) {
                bVar = null;
            } else {
                bVar = qVar.e();
            }
            if (qVar2 != null) {
                bVar2 = qVar2.e();
            }
            if (bVar == null || bVar2 == null || bVar.f(bVar2)) {
                return new x(aVar, bVar, bVar2);
            }
            throw new IllegalArgumentException("The lower limit must be come before than the upper limit");
        }
        throw new IllegalArgumentException("Must supply a chronology");
    }

    public org.joda.time.a L() {
        return M(f.f45274b);
    }

    public org.joda.time.a M(f fVar) {
        x xVar;
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        f fVar2 = f.f45274b;
        if (fVar == fVar2 && (xVar = this.R) != null) {
            return xVar;
        }
        org.joda.time.b bVar = this.P;
        if (bVar != null) {
            n q10 = bVar.q();
            q10.B(fVar);
            bVar = q10.e();
        }
        org.joda.time.b bVar2 = this.Q;
        if (bVar2 != null) {
            n q11 = bVar2.q();
            q11.B(fVar);
            bVar2 = q11.e();
        }
        x Y = Y(S().M(fVar), bVar, bVar2);
        if (fVar == fVar2) {
            this.R = Y;
        }
        return Y;
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        HashMap hashMap = new HashMap();
        aVar.f45730l = X(aVar.f45730l, hashMap);
        aVar.f45729k = X(aVar.f45729k, hashMap);
        aVar.f45728j = X(aVar.f45728j, hashMap);
        aVar.f45727i = X(aVar.f45727i, hashMap);
        aVar.f45726h = X(aVar.f45726h, hashMap);
        aVar.f45725g = X(aVar.f45725g, hashMap);
        aVar.f45724f = X(aVar.f45724f, hashMap);
        aVar.f45723e = X(aVar.f45723e, hashMap);
        aVar.f45722d = X(aVar.f45722d, hashMap);
        aVar.f45721c = X(aVar.f45721c, hashMap);
        aVar.f45720b = X(aVar.f45720b, hashMap);
        aVar.f45719a = X(aVar.f45719a, hashMap);
        aVar.E = W(aVar.E, hashMap);
        aVar.F = W(aVar.F, hashMap);
        aVar.G = W(aVar.G, hashMap);
        aVar.H = W(aVar.H, hashMap);
        aVar.I = W(aVar.I, hashMap);
        aVar.f45742x = W(aVar.f45742x, hashMap);
        aVar.f45743y = W(aVar.f45743y, hashMap);
        aVar.f45744z = W(aVar.f45744z, hashMap);
        aVar.D = W(aVar.D, hashMap);
        aVar.A = W(aVar.A, hashMap);
        aVar.B = W(aVar.B, hashMap);
        aVar.C = W(aVar.C, hashMap);
        aVar.f45731m = W(aVar.f45731m, hashMap);
        aVar.f45732n = W(aVar.f45732n, hashMap);
        aVar.f45733o = W(aVar.f45733o, hashMap);
        aVar.f45734p = W(aVar.f45734p, hashMap);
        aVar.f45735q = W(aVar.f45735q, hashMap);
        aVar.f45736r = W(aVar.f45736r, hashMap);
        aVar.f45737s = W(aVar.f45737s, hashMap);
        aVar.f45739u = W(aVar.f45739u, hashMap);
        aVar.f45738t = W(aVar.f45738t, hashMap);
        aVar.f45740v = W(aVar.f45740v, hashMap);
        aVar.f45741w = W(aVar.f45741w, hashMap);
    }

    /* access modifiers changed from: package-private */
    public void V(long j10, String str) {
        org.joda.time.b bVar = this.P;
        if (bVar == null || j10 >= bVar.getMillis()) {
            org.joda.time.b bVar2 = this.Q;
            if (bVar2 != null && j10 >= bVar2.getMillis()) {
                throw new c(str, false);
            }
            return;
        }
        throw new c(str, true);
    }

    public org.joda.time.b Z() {
        return this.P;
    }

    public org.joda.time.b a0() {
        return this.Q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (!S().equals(xVar.S()) || !ro.h.a(Z(), xVar.Z()) || !ro.h.a(a0(), xVar.a0())) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i10;
        int i11 = 0;
        if (Z() != null) {
            i10 = Z().hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 + 317351877;
        if (a0() != null) {
            i11 = a0().hashCode();
        }
        return i12 + i11 + (S().hashCode() * 7);
    }

    public long m(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        long m10 = S().m(i10, i11, i12, i13);
        V(m10, "resulting");
        return m10;
    }

    public long n(int i10, int i11, int i12, int i13, int i14, int i15, int i16) throws IllegalArgumentException {
        long n10 = S().n(i10, i11, i12, i13, i14, i15, i16);
        V(n10, "resulting");
        return n10;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LimitChronology[");
        sb2.append(S().toString());
        sb2.append(", ");
        String str2 = "NoLimit";
        if (Z() == null) {
            str = str2;
        } else {
            str = Z().toString();
        }
        sb2.append(str);
        sb2.append(", ");
        if (a0() != null) {
            str2 = a0().toString();
        }
        sb2.append(str2);
        sb2.append(']');
        return sb2.toString();
    }
}
