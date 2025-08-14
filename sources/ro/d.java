package ro;

import org.joda.time.c;
import org.joda.time.h;

public abstract class d extends b {

    /* renamed from: b  reason: collision with root package name */
    private final c f46382b;

    protected d(c cVar, org.joda.time.d dVar) {
        super(dVar);
        if (cVar == null) {
            throw new IllegalArgumentException("The field must not be null");
        } else if (cVar.v()) {
            this.f46382b = cVar;
        } else {
            throw new IllegalArgumentException("The field must be supported");
        }
    }

    public long C(long j10, int i10) {
        return this.f46382b.C(j10, i10);
    }

    public final c J() {
        return this.f46382b;
    }

    public int c(long j10) {
        return this.f46382b.c(j10);
    }

    public h l() {
        return this.f46382b.l();
    }

    public int o() {
        return this.f46382b.o();
    }

    public int p() {
        return this.f46382b.p();
    }

    public h r() {
        return this.f46382b.r();
    }

    public boolean u() {
        return this.f46382b.u();
    }
}
