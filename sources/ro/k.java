package ro;

import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;

public class k extends d {

    /* renamed from: c  reason: collision with root package name */
    private final int f46396c;

    /* renamed from: d  reason: collision with root package name */
    private final int f46397d;

    /* renamed from: e  reason: collision with root package name */
    private final int f46398e;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public k(c cVar, int i10) {
        this(cVar, cVar == null ? null : cVar.s(), i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public long A(long j10) {
        return J().A(j10);
    }

    public long B(long j10) {
        return J().B(j10);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, this.f46397d, this.f46398e);
        return super.C(j10, i10 - this.f46396c);
    }

    public long a(long j10, int i10) {
        long a10 = super.a(j10, i10);
        h.h(this, c(a10), this.f46397d, this.f46398e);
        return a10;
    }

    public long b(long j10, long j11) {
        long b10 = super.b(j10, j11);
        h.h(this, c(b10), this.f46397d, this.f46398e);
        return b10;
    }

    public int c(long j10) {
        return super.c(j10) + this.f46396c;
    }

    public h m() {
        return J().m();
    }

    public int o() {
        return this.f46398e;
    }

    public int p() {
        return this.f46397d;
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

    public k(c cVar, d dVar, int i10) {
        this(cVar, dVar, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public k(c cVar, d dVar, int i10, int i11, int i12) {
        super(cVar, dVar);
        if (i10 != 0) {
            this.f46396c = i10;
            if (i11 < cVar.p() + i10) {
                this.f46397d = cVar.p() + i10;
            } else {
                this.f46397d = i11;
            }
            if (i12 > cVar.o() + i10) {
                this.f46398e = cVar.o() + i10;
            } else {
                this.f46398e = i12;
            }
        } else {
            throw new IllegalArgumentException("The offset cannot be zero");
        }
    }
}
