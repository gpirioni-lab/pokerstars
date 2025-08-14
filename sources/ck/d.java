package ck;

import rj.b;
import rj.c;
import xj.a;

public final class d extends b {

    /* renamed from: a  reason: collision with root package name */
    final a f30441a;

    public d(a aVar) {
        this.f30441a = aVar;
    }

    /* access modifiers changed from: protected */
    public void n(c cVar) {
        uj.b b10 = uj.c.b();
        cVar.a(b10);
        try {
            this.f30441a.run();
            if (!b10.isDisposed()) {
                cVar.onComplete();
            }
        } catch (Throwable th2) {
            vj.b.b(th2);
            if (!b10.isDisposed()) {
                cVar.onError(th2);
            }
        }
    }
}
