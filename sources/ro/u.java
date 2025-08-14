package ro;

import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;

public final class u extends d {
    public u(c cVar, d dVar) {
        super(cVar, dVar);
        if (cVar.p() != 0) {
            throw new IllegalArgumentException("Wrapped field's minumum value must be zero");
        }
    }

    public long A(long j10) {
        return J().A(j10);
    }

    public long B(long j10) {
        return J().B(j10);
    }

    public long C(long j10, int i10) {
        int o10 = o();
        h.h(this, i10, 1, o10);
        if (i10 == o10) {
            i10 = 0;
        }
        return J().C(j10, i10);
    }

    public long a(long j10, int i10) {
        return J().a(j10, i10);
    }

    public long b(long j10, long j11) {
        return J().b(j10, j11);
    }

    public int c(long j10) {
        int c10 = J().c(j10);
        if (c10 == 0) {
            return o();
        }
        return c10;
    }

    public int j(long j10, long j11) {
        return J().j(j10, j11);
    }

    public long k(long j10, long j11) {
        return J().k(j10, j11);
    }

    public h m() {
        return J().m();
    }

    public int o() {
        return J().o() + 1;
    }

    public int p() {
        return 1;
    }

    public boolean t(long j10) {
        return J().t(j10);
    }

    public long w(long j10) {
        return J().w(j10);
    }

    public long x(long j10) {
        return J().x(j10);
    }

    public long y(long j10) {
        return J().y(j10);
    }

    public long z(long j10) {
        return J().z(j10);
    }
}
