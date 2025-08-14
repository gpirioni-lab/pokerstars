package ck;

import java.util.concurrent.atomic.AtomicInteger;
import rj.c;
import rj.d;

public final class b extends rj.b {

    /* renamed from: a  reason: collision with root package name */
    final d f30435a;

    /* renamed from: b  reason: collision with root package name */
    final xj.a f30436b;

    static final class a extends AtomicInteger implements c, uj.b {
        private static final long serialVersionUID = 4109457741734051389L;

        /* renamed from: a  reason: collision with root package name */
        final c f30437a;

        /* renamed from: b  reason: collision with root package name */
        final xj.a f30438b;

        /* renamed from: c  reason: collision with root package name */
        uj.b f30439c;

        a(c cVar, xj.a aVar) {
            this.f30437a = cVar;
            this.f30438b = aVar;
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f30439c, bVar)) {
                this.f30439c = bVar;
                this.f30437a.a(this);
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f30438b.run();
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    nk.a.p(th2);
                }
            }
        }

        public void dispose() {
            this.f30439c.dispose();
            b();
        }

        public boolean isDisposed() {
            return this.f30439c.isDisposed();
        }

        public void onComplete() {
            this.f30437a.onComplete();
            b();
        }

        public void onError(Throwable th2) {
            this.f30437a.onError(th2);
            b();
        }
    }

    public b(d dVar, xj.a aVar) {
        this.f30435a = dVar;
        this.f30436b = aVar;
    }

    /* access modifiers changed from: protected */
    public void n(c cVar) {
        this.f30435a.a(new a(cVar, this.f30436b));
    }
}
