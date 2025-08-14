package po;

import org.joda.time.d;
import ro.h;
import ro.i;

class k extends i {

    /* renamed from: d  reason: collision with root package name */
    protected final c f45771d;

    k(c cVar) {
        super(d.U(), cVar.a0());
        this.f45771d = cVar;
    }

    public long C(long j10, int i10) {
        h.h(this, i10, this.f45771d.v0(), this.f45771d.t0());
        return this.f45771d.M0(j10, i10);
    }

    public long E(long j10, int i10) {
        h.h(this, i10, this.f45771d.v0() - 1, this.f45771d.t0() + 1);
        return this.f45771d.M0(j10, i10);
    }

    public long a(long j10, int i10) {
        if (i10 == 0) {
            return j10;
        }
        return C(j10, h.b(c(j10), i10));
    }

    public long b(long j10, long j11) {
        return a(j10, h.g(j11));
    }

    public int c(long j10) {
        return this.f45771d.E0(j10);
    }

    public long k(long j10, long j11) {
        if (j10 < j11) {
            return -this.f45771d.F0(j11, j10);
        }
        return this.f45771d.F0(j10, j11);
    }

    public org.joda.time.h m() {
        return this.f45771d.i();
    }

    public int o() {
        return this.f45771d.t0();
    }

    public int p() {
        return this.f45771d.v0();
    }

    public org.joda.time.h r() {
        return null;
    }

    public boolean t(long j10) {
        return this.f45771d.L0(c(j10));
    }

    public boolean u() {
        return false;
    }

    public long w(long j10) {
        return j10 - y(j10);
    }

    public long x(long j10) {
        int c10 = c(j10);
        if (j10 != this.f45771d.H0(c10)) {
            return this.f45771d.H0(c10 + 1);
        }
        return j10;
    }

    public long y(long j10) {
        return this.f45771d.H0(c(j10));
    }
}
