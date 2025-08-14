package po;

import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.a;
import org.joda.time.b;
import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.f;
import org.joda.time.i;
import org.joda.time.q;
import org.joda.time.s;
import po.a;
import ro.g;
import ro.k;
import ro.o;
import ro.r;
import ro.t;

public final class l extends a {
    private static final c P = new h("BE");
    private static final ConcurrentHashMap<f, l> Q = new ConcurrentHashMap<>();
    private static final l R = V(f.f45274b);
    private static final long serialVersionUID = -3474595157769370126L;

    private l(a aVar, Object obj) {
        super(aVar, obj);
    }

    public static l V(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        ConcurrentHashMap<f, l> concurrentHashMap = Q;
        l lVar = concurrentHashMap.get(fVar);
        if (lVar != null) {
            return lVar;
        }
        l lVar2 = new l(n.a0(fVar, (s) null), (Object) null);
        l lVar3 = new l(x.Y(lVar2, new b(1, 1, 1, 0, 0, 0, 0, lVar2), (q) null), "");
        l putIfAbsent = concurrentHashMap.putIfAbsent(fVar, lVar3);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        return lVar3;
    }

    public static l W() {
        return R;
    }

    private Object readResolve() {
        a S = S();
        if (S == null) {
            return W();
        }
        return V(S.o());
    }

    public a L() {
        return R;
    }

    public a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        return V(fVar);
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        if (T() == null) {
            aVar.f45730l = t.s(i.c());
            k kVar = new k(new r(this, aVar.E), 543);
            aVar.E = kVar;
            aVar.F = new ro.f(kVar, aVar.f45730l, d.W());
            aVar.B = new k(new r(this, aVar.B), 543);
            g gVar = new g(new k(aVar.F, 99), aVar.f45730l, d.x(), 100);
            aVar.H = gVar;
            aVar.f45729k = gVar.l();
            aVar.G = new k(new o((g) aVar.H), d.V(), 1);
            aVar.C = new k(new o(aVar.B, aVar.f45729k, d.T(), 100), d.T(), 1);
            aVar.I = P;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            return o().equals(((l) obj).o());
        }
        return false;
    }

    public int hashCode() {
        return 499287079 + o().hashCode();
    }

    public String toString() {
        f o10 = o();
        if (o10 == null) {
            return "BuddhistChronology";
        }
        return "BuddhistChronology" + '[' + o10.n() + ']';
    }
}
