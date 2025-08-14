package ro;

import org.joda.time.d;
import org.joda.time.h;

public abstract class m extends b {

    /* renamed from: b  reason: collision with root package name */
    final long f46401b;

    /* renamed from: c  reason: collision with root package name */
    private final h f46402c;

    public m(d dVar, h hVar) {
        super(dVar);
        if (hVar.n()) {
            long m10 = hVar.m();
            this.f46401b = m10;
            if (m10 >= 1) {
                this.f46402c = hVar;
                return;
            }
            throw new IllegalArgumentException("The unit milliseconds must be at least 1");
        }
        throw new IllegalArgumentException("Unit duration field must be precise");
    }

    public long C(long j10, int i10) {
        h.h(this, i10, p(), J(j10, i10));
        return j10 + (((long) (i10 - c(j10))) * this.f46401b);
    }

    /* access modifiers changed from: protected */
    public int J(long j10, int i10) {
        return I(j10);
    }

    public final long K() {
        return this.f46401b;
    }

    public h l() {
        return this.f46402c;
    }

    public int p() {
        return 0;
    }

    public boolean u() {
        return false;
    }

    public long w(long j10) {
        if (j10 >= 0) {
            return j10 % this.f46401b;
        }
        long j11 = this.f46401b;
        return (((j10 + 1) % j11) + j11) - 1;
    }

    public long x(long j10) {
        if (j10 <= 0) {
            return j10 - (j10 % this.f46401b);
        }
        long j11 = j10 - 1;
        long j12 = this.f46401b;
        return (j11 - (j11 % j12)) + j12;
    }

    public long y(long j10) {
        long j11;
        if (j10 >= 0) {
            j11 = j10 % this.f46401b;
        } else {
            long j12 = j10 + 1;
            j11 = this.f46401b;
            j10 = j12 - (j12 % j11);
        }
        return j10 - j11;
    }
}
