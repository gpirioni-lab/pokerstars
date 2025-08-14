package ro;

import org.joda.time.c;
import org.joda.time.d;
import org.joda.time.h;

public class o extends d {

    /* renamed from: c  reason: collision with root package name */
    final int f46404c;

    /* renamed from: d  reason: collision with root package name */
    final h f46405d;

    /* renamed from: e  reason: collision with root package name */
    final h f46406e;

    public o(c cVar, h hVar, d dVar, int i10) {
        super(cVar, dVar);
        if (i10 >= 2) {
            this.f46406e = hVar;
            this.f46405d = cVar.l();
            this.f46404c = i10;
            return;
        }
        throw new IllegalArgumentException("The divisor must be at least 2");
    }

    private int K(int i10) {
        if (i10 >= 0) {
            return i10 / this.f46404c;
        }
        return ((i10 + 1) / this.f46404c) - 1;
    }

    public long A(long j10) {
        return J().A(j10);
    }

    public long B(long j10) {
        return J().B(j10);
    }

    public long C(long j10, int i10) {
        h.h(this, i10, 0, this.f46404c - 1);
        return J().C(j10, (K(J().c(j10)) * this.f46404c) + i10);
    }

    public int c(long j10) {
        int c10 = J().c(j10);
        if (c10 >= 0) {
            return c10 % this.f46404c;
        }
        int i10 = this.f46404c;
        return (i10 - 1) + ((c10 + 1) % i10);
    }

    public h l() {
        return this.f46405d;
    }

    public int o() {
        return this.f46404c - 1;
    }

    public int p() {
        return 0;
    }

    public h r() {
        return this.f46406e;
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

    public o(g gVar) {
        this(gVar, gVar.s());
    }

    public o(g gVar, d dVar) {
        this(gVar, gVar.J().l(), dVar);
    }

    public o(g gVar, h hVar, d dVar) {
        super(gVar.J(), dVar);
        this.f46404c = gVar.f46387c;
        this.f46405d = hVar;
        this.f46406e = gVar.f46388d;
    }
}
