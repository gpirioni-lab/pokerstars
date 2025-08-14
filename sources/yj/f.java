package yj;

import java.util.concurrent.atomic.AtomicReference;
import uj.b;

public final class f extends AtomicReference<b> implements b {
    private static final long serialVersionUID = -754898800686245608L;

    public f() {
    }

    public boolean a(b bVar) {
        return b.replace(this, bVar);
    }

    public void dispose() {
        b.dispose(this);
    }

    public boolean isDisposed() {
        return b.isDisposed((b) get());
    }

    public f(b bVar) {
        lazySet(bVar);
    }
}
