package ro;

import org.joda.time.h;
import org.joda.time.i;

public class p extends e {
    private static final long serialVersionUID = -3205227092378684157L;

    /* renamed from: c  reason: collision with root package name */
    private final int f46407c;

    public p(h hVar, i iVar, int i10) {
        super(hVar, iVar);
        if (i10 == 0 || i10 == 1) {
            throw new IllegalArgumentException("The scalar must not be 0 or 1");
        }
        this.f46407c = i10;
    }

    public long a(long j10, int i10) {
        return t().c(j10, ((long) i10) * ((long) this.f46407c));
    }

    public long c(long j10, long j11) {
        return t().c(j10, h.d(j11, this.f46407c));
    }

    public int d(long j10, long j11) {
        return t().d(j10, j11) / this.f46407c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (t().equals(pVar.t()) && l() == pVar.l() && this.f46407c == pVar.f46407c) {
            return true;
        }
        return false;
    }

    public long g(long j10, long j11) {
        return t().g(j10, j11) / ((long) this.f46407c);
    }

    public int hashCode() {
        long j10 = (long) this.f46407c;
        return ((int) (j10 ^ (j10 >>> 32))) + l().hashCode() + t().hashCode();
    }

    public long m() {
        return t().m() * ((long) this.f46407c);
    }
}
