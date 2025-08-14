package ro;

import org.joda.time.i;

public class n extends c {
    private static final long serialVersionUID = -8346152187724495365L;

    /* renamed from: b  reason: collision with root package name */
    private final long f46403b;

    public n(i iVar, long j10) {
        super(iVar);
        this.f46403b = j10;
    }

    public long a(long j10, int i10) {
        return h.c(j10, ((long) i10) * this.f46403b);
    }

    public long c(long j10, long j11) {
        return h.c(j10, h.e(j11, this.f46403b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (l() == nVar.l() && this.f46403b == nVar.f46403b) {
            return true;
        }
        return false;
    }

    public long g(long j10, long j11) {
        return h.f(j10, j11) / this.f46403b;
    }

    public int hashCode() {
        long j10 = this.f46403b;
        return ((int) (j10 ^ (j10 >>> 32))) + l().hashCode();
    }

    public final long m() {
        return this.f46403b;
    }

    public final boolean n() {
        return true;
    }
}
