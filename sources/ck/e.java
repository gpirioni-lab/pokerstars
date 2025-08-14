package ck;

import java.util.concurrent.Callable;
import nk.a;
import rj.b;
import rj.c;

public final class e extends b {

    /* renamed from: a  reason: collision with root package name */
    final Callable<?> f30442a;

    public e(Callable<?> callable) {
        this.f30442a = callable;
    }

    /* access modifiers changed from: protected */
    public void n(c cVar) {
        uj.b b10 = uj.c.b();
        cVar.a(b10);
        try {
            this.f30442a.call();
            if (!b10.isDisposed()) {
                cVar.onComplete();
            }
        } catch (Throwable th2) {
            vj.b.b(th2);
            if (!b10.isDisposed()) {
                cVar.onError(th2);
            } else {
                a.p(th2);
            }
        }
    }
}
