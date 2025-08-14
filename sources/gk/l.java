package gk;

import rj.k;
import xj.e;
import zj.b;

public final class l<T, U> extends a<T, U> {

    /* renamed from: b  reason: collision with root package name */
    final e<? super T, ? extends U> f38545b;

    static final class a<T, U> extends bk.a<T, U> {

        /* renamed from: f  reason: collision with root package name */
        final e<? super T, ? extends U> f38546f;

        a(rj.l<? super U> lVar, e<? super T, ? extends U> eVar) {
            super(lVar);
            this.f38546f = eVar;
        }

        public void onNext(T t10) {
            if (!this.f29321d) {
                if (this.f29322e != 0) {
                    this.f29318a.onNext(null);
                    return;
                }
                try {
                    this.f29318a.onNext(b.d(this.f38546f.apply(t10), "The mapper function returned a null value."));
                } catch (Throwable th2) {
                    d(th2);
                }
            }
        }

        public U poll() throws Exception {
            T poll = this.f29320c.poll();
            if (poll != null) {
                return b.d(this.f38546f.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }

        public int requestFusion(int i10) {
            return e(i10);
        }
    }

    public l(k<T> kVar, e<? super T, ? extends U> eVar) {
        super(kVar);
        this.f38545b = eVar;
    }

    public void w(rj.l<? super U> lVar) {
        this.f38470a.b(new a(lVar, this.f38545b));
    }
}
