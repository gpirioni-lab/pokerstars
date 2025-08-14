package bk;

import java.util.concurrent.atomic.AtomicReference;
import rj.c;
import uj.b;
import xj.a;

public final class d extends AtomicReference<b> implements c, b, xj.d<Throwable> {
    private static final long serialVersionUID = -4361286194466301354L;

    /* renamed from: a  reason: collision with root package name */
    final xj.d<? super Throwable> f29323a;

    /* renamed from: b  reason: collision with root package name */
    final a f29324b;

    public d(a aVar) {
        this.f29323a = this;
        this.f29324b = aVar;
    }

    public void a(b bVar) {
        yj.b.setOnce(this, bVar);
    }

    /* renamed from: b */
    public void accept(Throwable th2) {
        nk.a.p(new vj.d(th2));
    }

    public void dispose() {
        yj.b.dispose(this);
    }

    public boolean isDisposed() {
        return get() == yj.b.DISPOSED;
    }

    public void onComplete() {
        try {
            this.f29324b.run();
        } catch (Throwable th2) {
            vj.b.b(th2);
            nk.a.p(th2);
        }
        lazySet(yj.b.DISPOSED);
    }

    public void onError(Throwable th2) {
        try {
            this.f29323a.accept(th2);
        } catch (Throwable th3) {
            vj.b.b(th3);
            nk.a.p(th3);
        }
        lazySet(yj.b.DISPOSED);
    }

    public d(xj.d<? super Throwable> dVar, a aVar) {
        this.f29323a = dVar;
        this.f29324b = aVar;
    }
}
