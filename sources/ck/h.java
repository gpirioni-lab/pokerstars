package ck;

import bk.c;
import rj.d;
import rj.j;
import rj.l;
import uj.b;

public final class h<T> extends j<T> {

    /* renamed from: a  reason: collision with root package name */
    final d f30448a;

    static final class a extends c<Void> implements rj.c {

        /* renamed from: a  reason: collision with root package name */
        final l<?> f30449a;

        /* renamed from: b  reason: collision with root package name */
        b f30450b;

        a(l<?> lVar) {
            this.f30449a = lVar;
        }

        public void a(b bVar) {
            if (yj.b.validate(this.f30450b, bVar)) {
                this.f30450b = bVar;
                this.f30449a.a(this);
            }
        }

        /* renamed from: b */
        public Void poll() throws Exception {
            return null;
        }

        public void clear() {
        }

        public void dispose() {
            this.f30450b.dispose();
        }

        public boolean isDisposed() {
            return this.f30450b.isDisposed();
        }

        public boolean isEmpty() {
            return true;
        }

        public void onComplete() {
            this.f30449a.onComplete();
        }

        public void onError(Throwable th2) {
            this.f30449a.onError(th2);
        }

        public int requestFusion(int i10) {
            return i10 & 2;
        }
    }

    public h(d dVar) {
        this.f30448a = dVar;
    }

    /* access modifiers changed from: protected */
    public void w(l<? super T> lVar) {
        this.f30448a.a(new a(lVar));
    }
}
