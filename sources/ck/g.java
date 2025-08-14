package ck;

import rj.b;
import rj.c;
import rj.d;

public final class g extends b {

    /* renamed from: a  reason: collision with root package name */
    final d f30444a;

    /* renamed from: b  reason: collision with root package name */
    final xj.g<? super Throwable> f30445b;

    final class a implements c {

        /* renamed from: a  reason: collision with root package name */
        private final c f30446a;

        a(c cVar) {
            this.f30446a = cVar;
        }

        public void a(uj.b bVar) {
            this.f30446a.a(bVar);
        }

        public void onComplete() {
            this.f30446a.onComplete();
        }

        public void onError(Throwable th2) {
            try {
                if (g.this.f30445b.test(th2)) {
                    this.f30446a.onComplete();
                } else {
                    this.f30446a.onError(th2);
                }
            } catch (Throwable th3) {
                vj.b.b(th3);
                this.f30446a.onError(new vj.a(th2, th3));
            }
        }
    }

    public g(d dVar, xj.g<? super Throwable> gVar) {
        this.f30444a = dVar;
        this.f30445b = gVar;
    }

    /* access modifiers changed from: protected */
    public void n(c cVar) {
        this.f30444a.a(new a(cVar));
    }
}
