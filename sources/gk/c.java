package gk;

import rj.k;
import rj.l;
import uj.b;
import xj.d;

public final class c<T> extends a<T, T> {

    /* renamed from: b  reason: collision with root package name */
    final d<? super T> f38500b;

    /* renamed from: c  reason: collision with root package name */
    final d<? super Throwable> f38501c;

    /* renamed from: d  reason: collision with root package name */
    final xj.a f38502d;

    /* renamed from: e  reason: collision with root package name */
    final xj.a f38503e;

    static final class a<T> implements l<T>, b {

        /* renamed from: a  reason: collision with root package name */
        final l<? super T> f38504a;

        /* renamed from: b  reason: collision with root package name */
        final d<? super T> f38505b;

        /* renamed from: c  reason: collision with root package name */
        final d<? super Throwable> f38506c;

        /* renamed from: d  reason: collision with root package name */
        final xj.a f38507d;

        /* renamed from: e  reason: collision with root package name */
        final xj.a f38508e;

        /* renamed from: f  reason: collision with root package name */
        b f38509f;

        /* renamed from: g  reason: collision with root package name */
        boolean f38510g;

        a(l<? super T> lVar, d<? super T> dVar, d<? super Throwable> dVar2, xj.a aVar, xj.a aVar2) {
            this.f38504a = lVar;
            this.f38505b = dVar;
            this.f38506c = dVar2;
            this.f38507d = aVar;
            this.f38508e = aVar2;
        }

        public void a(b bVar) {
            if (yj.b.validate(this.f38509f, bVar)) {
                this.f38509f = bVar;
                this.f38504a.a(this);
            }
        }

        public void dispose() {
            this.f38509f.dispose();
        }

        public boolean isDisposed() {
            return this.f38509f.isDisposed();
        }

        public void onComplete() {
            if (!this.f38510g) {
                try {
                    this.f38507d.run();
                    this.f38510g = true;
                    this.f38504a.onComplete();
                    try {
                        this.f38508e.run();
                    } catch (Throwable th2) {
                        vj.b.b(th2);
                        nk.a.p(th2);
                    }
                } catch (Throwable th3) {
                    vj.b.b(th3);
                    onError(th3);
                }
            }
        }

        public void onError(Throwable th2) {
            if (this.f38510g) {
                nk.a.p(th2);
                return;
            }
            this.f38510g = true;
            try {
                this.f38506c.accept(th2);
            } catch (Throwable th3) {
                vj.b.b(th3);
                th2 = new vj.a(th2, th3);
            }
            this.f38504a.onError(th2);
            try {
                this.f38508e.run();
            } catch (Throwable th4) {
                vj.b.b(th4);
                nk.a.p(th4);
            }
        }

        public void onNext(T t10) {
            if (!this.f38510g) {
                try {
                    this.f38505b.accept(t10);
                    this.f38504a.onNext(t10);
                } catch (Throwable th2) {
                    vj.b.b(th2);
                    this.f38509f.dispose();
                    onError(th2);
                }
            }
        }
    }

    public c(k<T> kVar, d<? super T> dVar, d<? super Throwable> dVar2, xj.a aVar, xj.a aVar2) {
        super(kVar);
        this.f38500b = dVar;
        this.f38501c = dVar2;
        this.f38502d = aVar;
        this.f38503e = aVar2;
    }

    public void w(l<? super T> lVar) {
        this.f38470a.b(new a(lVar, this.f38500b, this.f38501c, this.f38502d, this.f38503e));
    }
}
