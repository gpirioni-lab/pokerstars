package po;

import org.joda.time.d;
import ro.h;
import ro.i;

class g extends i {

    /* renamed from: d  reason: collision with root package name */
    private final c f45765d;

    /* renamed from: e  reason: collision with root package name */
    private final int f45766e;

    /* renamed from: f  reason: collision with root package name */
    private final int f45767f;

    g(c cVar, int i10) {
        super(d.O(), cVar.Z());
        this.f45765d = cVar;
        this.f45766e = cVar.r0();
        this.f45767f = i10;
    }

    public long C(long j10, int i10) {
        h.h(this, i10, 1, this.f45766e);
        int E0 = this.f45765d.E0(j10);
        int f02 = this.f45765d.f0(j10, E0);
        int p02 = this.f45765d.p0(E0, i10);
        if (f02 > p02) {
            f02 = p02;
        }
        return this.f45765d.I0(E0, i10, f02) + ((long) this.f45765d.u0(j10));
    }

    public long a(long j10, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 == 0) {
            return j10;
        }
        long u02 = (long) this.f45765d.u0(j10);
        int E0 = this.f45765d.E0(j10);
        int y02 = this.f45765d.y0(j10, E0);
        int i16 = y02 - 1;
        int i17 = i16 + i10;
        if (y02 <= 0 || i17 >= 0) {
            i11 = E0;
        } else {
            if (Math.signum((float) (this.f45766e + i10)) == Math.signum((float) i10)) {
                i15 = E0 - 1;
                i14 = i10 + this.f45766e;
            } else {
                i15 = E0 + 1;
                i14 = i10 - this.f45766e;
            }
            int i18 = i15;
            i17 = i14 + i16;
            i11 = i18;
        }
        if (i17 >= 0) {
            int i19 = this.f45766e;
            i12 = i11 + (i17 / i19);
            i13 = (i17 % i19) + 1;
        } else {
            i12 = (i11 + (i17 / this.f45766e)) - 1;
            int abs = Math.abs(i17);
            int i20 = this.f45766e;
            int i21 = abs % i20;
            if (i21 == 0) {
                i21 = i20;
            }
            i13 = (i20 - i21) + 1;
            if (i13 == 1) {
                i12++;
            }
        }
        int g02 = this.f45765d.g0(j10, E0, y02);
        int p02 = this.f45765d.p0(i12, i13);
        if (g02 > p02) {
            g02 = p02;
        }
        return this.f45765d.I0(i12, i13, g02) + u02;
    }

    public long b(long j10, long j11) {
        long j12;
        long j13;
        long j14 = j10;
        long j15 = j11;
        int i10 = (int) j15;
        if (((long) i10) == j15) {
            return a(j14, i10);
        }
        long u02 = (long) this.f45765d.u0(j14);
        int E0 = this.f45765d.E0(j14);
        int y02 = this.f45765d.y0(j14, E0);
        long j16 = ((long) (y02 - 1)) + j15;
        if (j16 >= 0) {
            int i11 = this.f45766e;
            j12 = ((long) E0) + (j16 / ((long) i11));
            j13 = (j16 % ((long) i11)) + 1;
        } else {
            j12 = (((long) E0) + (j16 / ((long) this.f45766e))) - 1;
            long abs = Math.abs(j16);
            int i12 = this.f45766e;
            int i13 = (int) (abs % ((long) i12));
            if (i13 == 0) {
                i13 = i12;
            }
            j13 = (long) ((i12 - i13) + 1);
            if (j13 == 1) {
                j12++;
            }
        }
        if (j12 < ((long) this.f45765d.v0()) || j12 > ((long) this.f45765d.t0())) {
            throw new IllegalArgumentException("Magnitude of add amount is too large: " + j15);
        }
        int i14 = (int) j12;
        int i15 = (int) j13;
        int g02 = this.f45765d.g0(j14, E0, y02);
        int p02 = this.f45765d.p0(i14, i15);
        if (g02 > p02) {
            g02 = p02;
        }
        return this.f45765d.I0(i14, i15, g02) + u02;
    }

    public int c(long j10) {
        return this.f45765d.x0(j10);
    }

    public long k(long j10, long j11) {
        if (j10 < j11) {
            return (long) (-j(j11, j10));
        }
        int E0 = this.f45765d.E0(j10);
        int y02 = this.f45765d.y0(j10, E0);
        int E02 = this.f45765d.E0(j11);
        int y03 = this.f45765d.y0(j11, E02);
        long j12 = ((((long) (E0 - E02)) * ((long) this.f45766e)) + ((long) y02)) - ((long) y03);
        int g02 = this.f45765d.g0(j10, E0, y02);
        if (g02 == this.f45765d.p0(E0, y02) && this.f45765d.g0(j11, E02, y03) > g02) {
            j11 = this.f45765d.f().C(j11, g02);
        }
        if (j10 - this.f45765d.J0(E0, y02) < j11 - this.f45765d.J0(E02, y03)) {
            return j12 - 1;
        }
        return j12;
    }

    public org.joda.time.h m() {
        return this.f45765d.i();
    }

    public int o() {
        return this.f45766e;
    }

    public int p() {
        return 1;
    }

    public org.joda.time.h r() {
        return this.f45765d.Q();
    }

    public boolean t(long j10) {
        int E0 = this.f45765d.E0(j10);
        if (!this.f45765d.L0(E0) || this.f45765d.y0(j10, E0) != this.f45767f) {
            return false;
        }
        return true;
    }

    public boolean u() {
        return false;
    }

    public long w(long j10) {
        return j10 - y(j10);
    }

    public long y(long j10) {
        int E0 = this.f45765d.E0(j10);
        return this.f45765d.J0(E0, this.f45765d.y0(j10, E0));
    }
}
