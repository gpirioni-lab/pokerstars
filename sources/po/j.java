package po;

import org.joda.time.d;
import ro.h;
import ro.i;

final class j extends i {

    /* renamed from: d  reason: collision with root package name */
    private final c f45770d;

    j(c cVar) {
        super(d.S(), cVar.a0());
        this.f45770d = cVar;
    }

    public long C(long j10, int i10) {
        h.h(this, Math.abs(i10), this.f45770d.v0(), this.f45770d.t0());
        int c10 = c(j10);
        if (c10 == i10) {
            return j10;
        }
        int h02 = this.f45770d.h0(j10);
        int C0 = this.f45770d.C0(c10);
        int C02 = this.f45770d.C0(i10);
        if (C02 < C0) {
            C0 = C02;
        }
        int A0 = this.f45770d.A0(j10);
        if (A0 <= C0) {
            C0 = A0;
        }
        long M0 = this.f45770d.M0(j10, i10);
        int c11 = c(M0);
        if (c11 < i10) {
            M0 += 604800000;
        } else if (c11 > i10) {
            M0 -= 604800000;
        }
        return this.f45770d.g().C(M0 + (((long) (C0 - this.f45770d.A0(M0))) * 604800000), h02);
    }

    public long a(long j10, int i10) {
        return i10 == 0 ? j10 : C(j10, c(j10) + i10);
    }

    public long b(long j10, long j11) {
        return a(j10, h.g(j11));
    }

    public int c(long j10) {
        return this.f45770d.D0(j10);
    }

    public long k(long j10, long j11) {
        if (j10 < j11) {
            return (long) (-j(j11, j10));
        }
        int c10 = c(j10);
        int c11 = c(j11);
        long w10 = w(j10);
        long w11 = w(j11);
        if (w11 >= 31449600000L && this.f45770d.C0(c10) <= 52) {
            w11 -= 604800000;
        }
        int i10 = c10 - c11;
        if (w10 < w11) {
            i10--;
        }
        return (long) i10;
    }

    public org.joda.time.h m() {
        return this.f45770d.H();
    }

    public int o() {
        return this.f45770d.t0();
    }

    public int p() {
        return this.f45770d.v0();
    }

    public org.joda.time.h r() {
        return null;
    }

    public boolean t(long j10) {
        c cVar = this.f45770d;
        return cVar.C0(cVar.D0(j10)) > 52;
    }

    public boolean u() {
        return false;
    }

    public long w(long j10) {
        return j10 - y(j10);
    }

    public long y(long j10) {
        long y10 = this.f45770d.G().y(j10);
        int A0 = this.f45770d.A0(y10);
        if (A0 > 1) {
            return y10 - (((long) (A0 - 1)) * 604800000);
        }
        return y10;
    }
}
