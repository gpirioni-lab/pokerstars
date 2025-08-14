package uj;

import java.util.concurrent.atomic.AtomicReference;
import zj.b;

abstract class d<T> extends AtomicReference<T> implements b {
    private static final long serialVersionUID = 6537757548749041217L;

    d(T t10) {
        super(b.d(t10, "value is null"));
    }

    /* access modifiers changed from: protected */
    public abstract void a(T t10);

    public final void dispose() {
        Object andSet;
        if (get() != null && (andSet = getAndSet((Object) null)) != null) {
            a(andSet);
        }
    }

    public final boolean isDisposed() {
        return get() == null;
    }
}
