package po;

import org.joda.time.c;
import ro.d;
import ro.h;

final class s extends d {

    /* renamed from: c  reason: collision with root package name */
    private final c f45802c;

    s(c cVar, c cVar2) {
        super(cVar, org.joda.time.d.W());
        this.f45802c = cVar2;
    }

    public long C(long j10, int i10) {
        h.h(this, i10, 1, o());
        if (this.f45802c.E0(j10) <= 0) {
            i10 = 1 - i10;
        }
        return super.C(j10, i10);
    }

    public long a(long j10, int i10) {
        return J().a(j10, i10);
    }

    public long b(long j10, long j11) {
        return J().b(j10, j11);
    }

    public int c(long j10) {
        int c10 = J().c(j10);
        return c10 <= 0 ? 1 - c10 : c10;
    }

    public int j(long j10, long j11) {
        return J().j(j10, j11);
    }

    public long k(long j10, long j11) {
        return J().k(j10, j11);
    }

    public int o() {
        return J().o();
    }

    public int p() {
        return 1;
    }

    public org.joda.time.h r() {
        return this.f45802c.k();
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
}
