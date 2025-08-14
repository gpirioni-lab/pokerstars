package ro;

import org.joda.time.d;
import org.joda.time.h;

public abstract class i extends b {

    /* renamed from: b  reason: collision with root package name */
    final long f46392b;

    /* renamed from: c  reason: collision with root package name */
    private final h f46393c;

    private final class a extends c {
        private static final long serialVersionUID = -203813474600094134L;

        a(org.joda.time.i iVar) {
            super(iVar);
        }

        public long a(long j10, int i10) {
            return i.this.a(j10, i10);
        }

        public long c(long j10, long j11) {
            return i.this.b(j10, j11);
        }

        public int d(long j10, long j11) {
            return i.this.j(j10, j11);
        }

        public long g(long j10, long j11) {
            return i.this.k(j10, j11);
        }

        public long m() {
            return i.this.f46392b;
        }

        public boolean n() {
            return false;
        }
    }

    public i(d dVar, long j10) {
        super(dVar);
        this.f46392b = j10;
        this.f46393c = new a(dVar.E());
    }

    public abstract long a(long j10, int i10);

    public abstract long b(long j10, long j11);

    public int j(long j10, long j11) {
        return h.g(k(j10, j11));
    }

    public abstract long k(long j10, long j11);

    public final h l() {
        return this.f46393c;
    }
}
