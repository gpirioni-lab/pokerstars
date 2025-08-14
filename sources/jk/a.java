package jk;

import java.util.concurrent.atomic.AtomicReference;
import rj.f;
import to.c;
import uj.b;
import xj.d;

public final class a<T> extends AtomicReference<c> implements f<T>, c, b {
    private static final long serialVersionUID = -7251123623727029452L;

    /* renamed from: a  reason: collision with root package name */
    final d<? super T> f39018a;

    /* renamed from: b  reason: collision with root package name */
    final d<? super Throwable> f39019b;

    /* renamed from: c  reason: collision with root package name */
    final xj.a f39020c;

    /* renamed from: d  reason: collision with root package name */
    final d<? super c> f39021d;

    public a(d<? super T> dVar, d<? super Throwable> dVar2, xj.a aVar, d<? super c> dVar3) {
        this.f39018a = dVar;
        this.f39019b = dVar2;
        this.f39020c = aVar;
        this.f39021d = dVar3;
    }

    public void b(c cVar) {
        if (kk.c.setOnce(this, cVar)) {
            try {
                this.f39021d.accept(this);
            } catch (Throwable th2) {
                vj.b.b(th2);
                cVar.cancel();
                onError(th2);
            }
        }
    }

    public void cancel() {
        kk.c.cancel(this);
    }

    public void dispose() {
        cancel();
    }

    public boolean isDisposed() {
        return get() == kk.c.CANCELLED;
    }

    public void onComplete() {
        Object obj = get();
        kk.c cVar = kk.c.CANCELLED;
        if (obj != cVar) {
            lazySet(cVar);
            try {
                this.f39020c.run();
            } catch (Throwable th2) {
                vj.b.b(th2);
                nk.a.p(th2);
            }
        }
    }

    public void onError(Throwable th2) {
        Object obj = get();
        kk.c cVar = kk.c.CANCELLED;
        if (obj != cVar) {
            lazySet(cVar);
            try {
                this.f39019b.accept(th2);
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
                this.f39018a.accept(t10);
            } catch (Throwable th2) {
                vj.b.b(th2);
                ((c) get()).cancel();
                onError(th2);
            }
        }
    }

    public void request(long j10) {
        ((c) get()).request(j10);
    }
}
