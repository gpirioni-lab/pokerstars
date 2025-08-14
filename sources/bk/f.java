package bk;

import java.util.concurrent.atomic.AtomicReference;
import rj.l;
import uj.b;
import xj.a;
import xj.d;

public final class f<T> extends AtomicReference<b> implements l<T>, b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* renamed from: a  reason: collision with root package name */
    final d<? super T> f29325a;

    /* renamed from: b  reason: collision with root package name */
    final d<? super Throwable> f29326b;

    /* renamed from: c  reason: collision with root package name */
    final a f29327c;

    /* renamed from: d  reason: collision with root package name */
    final d<? super b> f29328d;

    public f(d<? super T> dVar, d<? super Throwable> dVar2, a aVar, d<? super b> dVar3) {
        this.f29325a = dVar;
        this.f29326b = dVar2;
        this.f29327c = aVar;
        this.f29328d = dVar3;
    }

    public void a(b bVar) {
        if (yj.b.setOnce(this, bVar)) {
            try {
                this.f29328d.accept(this);
            } catch (Throwable th2) {
                vj.b.b(th2);
                bVar.dispose();
                onError(th2);
            }
        }
    }

    public void dispose() {
        yj.b.dispose(this);
    }

    public boolean isDisposed() {
        return get() == yj.b.DISPOSED;
    }

    public void onComplete() {
        if (!isDisposed()) {
            lazySet(yj.b.DISPOSED);
            try {
                this.f29327c.run();
            } catch (Throwable th2) {
                vj.b.b(th2);
                nk.a.p(th2);
            }
        }
    }

    public void onError(Throwable th2) {
        if (!isDisposed()) {
            lazySet(yj.b.DISPOSED);
            try {
                this.f29326b.accept(th2);
            } catch (Throwable th3) {
                vj.b.b(th3);
                nk.a.p(new vj.a(th2, th3));
            }
        } else {
            nk.a.p(th2);
        }
    }

    public void onNext(T t10) {
        if (!isDisposed()) {
            try {
                this.f29325a.accept(t10);
            } catch (Throwable th2) {
                vj.b.b(th2);
                ((b) get()).dispose();
                onError(th2);
            }
        }
    }
}
