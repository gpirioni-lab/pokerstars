package po;

import org.joda.time.d;
import org.joda.time.h;
import ro.m;

final class i extends m {

    /* renamed from: d  reason: collision with root package name */
    private final c f45769d;

    i(c cVar, h hVar) {
        super(d.R(), hVar);
        this.f45769d = cVar;
    }

    public int I(long j10) {
        return this.f45769d.C0(this.f45769d.D0(j10));
    }

    /* access modifiers changed from: protected */
    public int J(long j10, int i10) {
        if (i10 > 52) {
            return I(j10);
        }
        return 52;
    }

    public int c(long j10) {
        return this.f45769d.A0(j10);
    }

    public int o() {
        return 53;
    }

    public int p() {
        return 1;
    }

    public h r() {
        return this.f45769d.K();
    }

    public long w(long j10) {
        return super.w(j10 + 259200000);
    }

    public long x(long j10) {
        return super.x(j10 + 259200000) - 259200000;
    }

    public long y(long j10) {
        return super.y(j10 + 259200000) - 259200000;
    }
}
