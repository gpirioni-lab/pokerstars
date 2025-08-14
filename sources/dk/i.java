package dk;

import java.util.concurrent.atomic.AtomicLong;
import rj.e;
import rj.f;
import to.b;
import to.c;

public final class i<T> extends a<T, T> {

    static final class a<T> extends AtomicLong implements f<T>, c {
        private static final long serialVersionUID = -3176480756392482682L;

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38230a;

        /* renamed from: b  reason: collision with root package name */
        c f38231b;

        /* renamed from: c  reason: collision with root package name */
        boolean f38232c;

        a(b<? super T> bVar) {
            this.f38230a = bVar;
        }

        public void b(c cVar) {
            if (kk.c.validate(this.f38231b, cVar)) {
                this.f38231b = cVar;
                this.f38230a.b(this);
                cVar.request(Long.MAX_VALUE);
            }
        }

        public void cancel() {
            this.f38231b.cancel();
        }

        public void onComplete() {
            if (!this.f38232c) {
                this.f38232c = true;
                this.f38230a.onComplete();
            }
        }

        public void onError(Throwable th2) {
            if (this.f38232c) {
                nk.a.p(th2);
                return;
            }
            this.f38232c = true;
            this.f38230a.onError(th2);
        }

        public void onNext(T t10) {
            if (!this.f38232c) {
                if (get() != 0) {
                    this.f38230a.onNext(t10);
                    lk.c.d(this, 1);
                    return;
                }
                onError(new vj.c("could not emit value due to lack of requests"));
            }
        }

        public void request(long j10) {
            if (kk.c.validate(j10)) {
                lk.c.a(this, j10);
            }
        }
    }

    public i(e<T> eVar) {
        super(eVar);
    }

    /* access modifiers changed from: protected */
    public void r(b<? super T> bVar) {
        this.f38176b.q(new a(bVar));
    }
}
