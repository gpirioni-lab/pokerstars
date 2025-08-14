package ek;

import rj.b;
import rj.c;
import rj.h;
import rj.i;

public final class a<T> extends b {

    /* renamed from: a  reason: collision with root package name */
    final i<T> f38389a;

    /* renamed from: ek.a$a  reason: collision with other inner class name */
    static final class C0662a<T> implements h<T>, uj.b {

        /* renamed from: a  reason: collision with root package name */
        final c f38390a;

        /* renamed from: b  reason: collision with root package name */
        uj.b f38391b;

        C0662a(c cVar) {
            this.f38390a = cVar;
        }

        public void a(uj.b bVar) {
            if (yj.b.validate(this.f38391b, bVar)) {
                this.f38391b = bVar;
                this.f38390a.a(this);
            }
        }

        public void dispose() {
            this.f38391b.dispose();
            this.f38391b = yj.b.DISPOSED;
        }

        public boolean isDisposed() {
            return this.f38391b.isDisposed();
        }

        public void onComplete() {
            this.f38391b = yj.b.DISPOSED;
            this.f38390a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f38391b = yj.b.DISPOSED;
            this.f38390a.onError(th2);
        }

        public void onSuccess(T t10) {
            this.f38391b = yj.b.DISPOSED;
            this.f38390a.onComplete();
        }
    }

    public a(i<T> iVar) {
        this.f38389a = iVar;
    }

    /* access modifiers changed from: protected */
    public void n(c cVar) {
        this.f38389a.b(new C0662a(cVar));
    }
}
