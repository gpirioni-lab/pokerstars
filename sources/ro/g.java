package ro;

import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;

public class g extends d {

    /* renamed from: c  reason: collision with root package name */
    final int f46387c;

    /* renamed from: d  reason: collision with root package name */
    final h f46388d;

    /* renamed from: e  reason: collision with root package name */
    final h f46389e;

    /* renamed from: f  reason: collision with root package name */
    private final int f46390f;

    /* renamed from: g  reason: collision with root package name */
    private final int f46391g;

    public g(c cVar, d dVar, int i10) {
        this(cVar, cVar.r(), dVar, i10);
    }

    private int K(int i10) {
        if (i10 >= 0) {
            return i10 % this.f46387c;
        }
        int i11 = this.f46387c;
        return (i11 - 1) + ((i10 + 1) % i11);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, this.f46390f, this.f46391g);
        return J().C(j10, (i10 * this.f46387c) + K(J().c(j10)));
    }

    public long a(long j10, int i10) {
        return J().a(j10, i10 * this.f46387c);
    }

    public long b(long j10, long j11) {
        return J().b(j10, j11 * ((long) this.f46387c));
    }

    public int c(long j10) {
        int c10 = J().c(j10);
        if (c10 >= 0) {
            return c10 / this.f46387c;
        }
        return ((c10 + 1) / this.f46387c) - 1;
    }

    public int j(long j10, long j11) {
        return J().j(j10, j11) / this.f46387c;
    }

    public long k(long j10, long j11) {
        return J().k(j10, j11) / ((long) this.f46387c);
    }

    public h l() {
        return this.f46388d;
    }

    public int o() {
        return this.f46391g;
    }

    public int p() {
        return this.f46390f;
    }

    public h r() {
        h hVar = this.f46389e;
        if (hVar != null) {
            return hVar;
        }
        return super.r();
    }

    public long w(long j10) {
        return C(j10, c(J().w(j10)));
    }

    public long y(long j10) {
        c J = J();
        return J.y(J.C(j10, c(j10) * this.f46387c));
    }

    public g(c cVar, h hVar, d dVar, int i10) {
        super(cVar, dVar);
        if (i10 >= 2) {
            h l10 = cVar.l();
            if (l10 == null) {
                this.f46388d = null;
            } else {
                this.f46388d = new p(l10, dVar.E(), i10);
            }
            this.f46389e = hVar;
            this.f46387c = i10;
            int p10 = cVar.p();
            int i11 = p10 >= 0 ? p10 / i10 : ((p10 + 1) / i10) - 1;
            int o10 = cVar.o();
            int i12 = o10 >= 0 ? o10 / i10 : ((o10 + 1) / i10) - 1;
            this.f46390f = i11;
            this.f46391g = i12;
            return;
        }
        throw new IllegalArgumentException("The divisor must be at least 2");
    }
}
