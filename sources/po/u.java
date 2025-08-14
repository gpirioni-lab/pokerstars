package po;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;
import org.joda.time.d;
import org.joda.time.f;
import po.a;
import ro.g;
import ro.o;

public final class u extends a {
    private static final u P;
    private static final ConcurrentHashMap<f, u> Q;
    private static final long serialVersionUID = -6212696554273812441L;

    private static final class a implements Serializable {
        private static final long serialVersionUID = -6212696554273812441L;

        /* renamed from: a  reason: collision with root package name */
        private transient f f45805a;

        a(f fVar) {
            this.f45805a = fVar;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
            this.f45805a = (f) objectInputStream.readObject();
        }

        private Object readResolve() {
            return u.W(this.f45805a);
        }

        private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
            objectOutputStream.writeObject(this.f45805a);
        }
    }

    static {
        ConcurrentHashMap<f, u> concurrentHashMap = new ConcurrentHashMap<>();
        Q = concurrentHashMap;
        u uVar = new u(t.P0());
        P = uVar;
        concurrentHashMap.put(f.f45274b, uVar);
    }

    private u(org.joda.time.a aVar) {
        super(aVar, (Object) null);
    }

    public static u V() {
        return W(f.k());
    }

    public static u W(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        ConcurrentHashMap<f, u> concurrentHashMap = Q;
        u uVar = concurrentHashMap.get(fVar);
        if (uVar != null) {
            return uVar;
        }
        u uVar2 = new u(y.X(P, fVar));
        u putIfAbsent = concurrentHashMap.putIfAbsent(fVar, uVar2);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        return uVar2;
    }

    public static u X() {
        return P;
    }

    private Object writeReplace() {
        return new a(o());
    }

    public org.joda.time.a L() {
        return P;
    }

    public org.joda.time.a M(f fVar) {
        if (fVar == null) {
            fVar = f.k();
        }
        if (fVar == o()) {
            return this;
        }
        return W(fVar);
    }

    /* access modifiers changed from: protected */
    public void R(a.C0849a aVar) {
        if (S().o() == f.f45274b) {
            g gVar = new g(v.f45806c, d.x(), 100);
            aVar.H = gVar;
            aVar.f45729k = gVar.l();
            aVar.G = new o((g) aVar.H, d.V());
            aVar.C = new o((g) aVar.H, aVar.f45726h, d.T());
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            return o().equals(((u) obj).o());
        }
        return false;
    }

    public int hashCode() {
        return 800855 + o().hashCode();
    }

    public String toString() {
        f o10 = o();
        if (o10 == null) {
            return "ISOChronology";
        }
        return "ISOChronology" + '[' + o10.n() + ']';
    }
}
