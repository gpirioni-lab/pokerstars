package dk;

import java.util.concurrent.Callable;
import rj.e;
import to.b;

public final class c<T> extends e<T> {

    /* renamed from: b  reason: collision with root package name */
    final Callable<? extends Throwable> f38188b;

    public c(Callable<? extends Throwable> callable) {
        this.f38188b = callable;
    }

    public void r(b<? super T> bVar) {
        try {
            th = (Throwable) zj.b.d(this.f38188b.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th2) {
            th = th2;
            vj.b.b(th);
        }
        kk.b.error(th, bVar);
    }
}
