package dk;

import rj.e;
import rj.j;
import rj.l;
import to.b;
import to.c;

public final class d<T> extends e<T> {

    /* renamed from: b  reason: collision with root package name */
    private final j<T> f38189b;

    static final class a<T> implements l<T>, c {

        /* renamed from: a  reason: collision with root package name */
        final b<? super T> f38190a;

        /* renamed from: b  reason: collision with root package name */
        uj.b f38191b;

        a(b<? super T> bVar) {
            this.f38190a = bVar;
        }

        public void a(uj.b bVar) {
            this.f38191b = bVar;
            this.f38190a.b(this);
        }

        public void cancel() {
            this.f38191b.dispose();
        }

        public void onComplete() {
            this.f38190a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f38190a.onError(th2);
        }

        public void onNext(T t10) {
            this.f38190a.onNext(t10);
        }

        public void request(long j10) {
        }
    }

    public d(j<T> jVar) {
        this.f38189b = jVar;
    }

    /* access modifiers changed from: protected */
    public void r(b<? super T> bVar) {
        this.f38189b.b(new a(bVar));
    }
}
