package ro;

import java.io.Serializable;
import java.util.HashMap;
import org.joda.time.h;
import org.joda.time.i;

public final class t extends h implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static HashMap<i, t> f46417b = null;
    private static final long serialVersionUID = -6390301302770925357L;

    /* renamed from: a  reason: collision with root package name */
    private final i f46418a;

    private t(i iVar) {
        this.f46418a = iVar;
    }

    private Object readResolve() {
        return s(this.f46418a);
    }

    public static synchronized t s(i iVar) {
        t tVar;
        synchronized (t.class) {
            HashMap<i, t> hashMap = f46417b;
            if (hashMap == null) {
                f46417b = new HashMap<>(7);
                tVar = null;
            } else {
                tVar = hashMap.get(iVar);
            }
            if (tVar == null) {
                tVar = new t(iVar);
                f46417b.put(iVar, tVar);
            }
        }
        return tVar;
    }

    private UnsupportedOperationException u() {
        return new UnsupportedOperationException(this.f46418a + " field is unsupported");
    }

    public long a(long j10, int i10) {
        throw u();
    }

    public long c(long j10, long j11) {
        throw u();
    }

    public int d(long j10, long j11) {
        throw u();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.t() != null) {
            return tVar.t().equals(t());
        }
        if (t() == null) {
            return true;
        }
        return false;
    }

    public long g(long j10, long j11) {
        throw u();
    }

    public int hashCode() {
        return t().hashCode();
    }

    public final i l() {
        return this.f46418a;
    }

    public long m() {
        return 0;
    }

    public boolean n() {
        return true;
    }

    public boolean o() {
        return false;
    }

    /* renamed from: r */
    public int compareTo(h hVar) {
        return 0;
    }

    public String t() {
        return this.f46418a.e();
    }

    public String toString() {
        return "UnsupportedDurationField[" + t() + ']';
    }
}
