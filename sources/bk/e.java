package bk;

import java.util.concurrent.atomic.AtomicReference;
import nk.a;
import rj.c;
import uj.b;
import vj.d;

public final class e extends AtomicReference<b> implements c, b {
    private static final long serialVersionUID = -7545121636549663526L;

    public void a(b bVar) {
        yj.b.setOnce(this, bVar);
    }

    public void dispose() {
        yj.b.dispose(this);
    }

    public boolean isDisposed() {
        return get() == yj.b.DISPOSED;
    }

    public void onComplete() {
        lazySet(yj.b.DISPOSED);
    }

    public void onError(Throwable th2) {
        lazySet(yj.b.DISPOSED);
        a.p(new d(th2));
    }
}
