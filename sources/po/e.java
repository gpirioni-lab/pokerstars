package po;

import org.joda.time.d;
import org.joda.time.h;
import ro.m;

final class e extends m {

    /* renamed from: d  reason: collision with root package name */
    private final c f45760d;

    e(c cVar, h hVar) {
        super(d.C(), hVar);
        this.f45760d = cVar;
    }

    public int I(long j10) {
        return this.f45760d.n0(this.f45760d.E0(j10));
    }

    /* access modifiers changed from: protected */
    public int J(long j10, int i10) {
        int o02 = this.f45760d.o0() - 1;
        if (i10 > o02 || i10 < 1) {
            return I(j10);
        }
        return o02;
    }

    public int c(long j10) {
        return this.f45760d.i0(j10);
    }

    public int o() {
        return this.f45760d.o0();
    }

    public int p() {
        return 1;
    }

    public h r() {
        return this.f45760d.Q();
    }

    public boolean t(long j10) {
        return this.f45760d.K0(j10);
    }
}
