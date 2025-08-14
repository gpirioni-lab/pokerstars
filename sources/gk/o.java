package gk;

import java.util.concurrent.atomic.AtomicReference;
import rj.k;
import rj.l;
import rj.m;

public final class o<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final m f38563b;

    static final class a<T> extends AtomicReference<uj.b> implements l<T>, uj.b {
        private static final long serialVersionUID = 8094547886072529208L;

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38564a;

        /* renamed from: b  reason: collision with root package name */
        final AtomicReference<uj.b> f38565b = new AtomicReference<>();

        a(l<? super T> lVar) {
            this.f38564a = lVar;
        }

        public void a(uj.b bVar) {
            yj.b.setOnce(this.f38565b, bVar);
        }

        /* access modifiers changed from: package-private */
        public void b(uj.b bVar) {
            yj.b.setOnce(this, bVar);
        }

        public void dispose() {
            yj.b.dispose(this.f38565b);
            yj.b.dispose(this);
        }

        public boolean isDisposed() {
            return yj.b.isDisposed((uj.b) get());
        }

        public void onComplete() {
            this.f38564a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f38564a.onError(th2);
        }

        public void onNext(T t10) {
            this.f38564a.onNext(t10);
        }
    }

    final class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final a<T> f38566a;

        b(a<T> aVar) {
            this.f38566a = aVar;
        }

        public void run() {
            o.this.f38470a.b(this.f38566a);
        }
    }

    public o(k<T> kVar, m mVar) {
        super(kVar);
        this.f38563b = mVar;
    }

    public void w(l<? super T> lVar) {
        a aVar = new a(lVar);
        lVar.a(aVar);
        aVar.b(this.f38563b.b(new b(aVar)));
    }
}
