package dk;

import java.util.concurrent.atomic.AtomicLong;
import rj.e;
import rj.f;
import to.b;
import to.c;
import xj.d;

public final class h<T> extends a<T, T> implements d<T> {

    /* renamed from: c  reason: collision with root package name */
    final d<? super T> f38225c = this;

    static final class a<T> extends AtomicLong implements f<T>, c {
        private static final long serialVersionUID = -6246093802440953054L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38226a;

        /* renamed from: b  reason: collision with root package name */
        final d<? super T> f38227b;

        /* renamed from: c  reason: collision with root package name */
        c f38228c;

        /* renamed from: d  reason: collision with root package name */
        boolean f38229d;

        a(b<? super T> bVar, d<? super T> dVar) {
            this.f38226a = bVar;
            this.f38227b = dVar;
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38228c, cVar)) {
                this.f38228c = cVar;
                this.f38226a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public void cancel() {
            this.f38228c.cancel();
        }

        public void onComplete() {
            if (!this.f38229d) {
                this.f38229d = true;
                this.f38226a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38229d) {
                nk.a.p(th2);
                return;
            }
            this.f38229d = true;
            this.f38226a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f38229d) {
                if (get() != 0) {
                    this.f38226a.onNext(t10);
                    lk.c.d(this, 1);
                    return;
                }
                try {
                    this.f38227b.accept(t10);
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    cancel();
                    onError(th2);
                }
            }
        }

        public void request(long j10) {
            if (kk.c.validate(j10)) {
                lk.c.a(this, j10);
            }
        }
    }

    public h(e<T> eVar) {
        super(eVar);
    }

    public void accept(T t10) {
    }

    /* access modifiers changed from: protected */
    public void r(b<? super T> bVar) {
        this.f38176b.q(new a(bVar, this.f38225c));
    }
}
