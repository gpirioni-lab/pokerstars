package ik;

import java.util.concurrent.Callable;

public final class i extends a implements Callable<Void> {
    private static final long serialVersionUID = 1811839108042568751L;

    public i(Runnable runnable) {
        super(runnable);
    }

    /* renamed from: b */
    public Void call() throws Exception {
        this.f38772b = Thread.currentThread();
        try {
            this.f38771a.run();
            return null;
        } finally {
            lazySet(a.f38769c);
            this.f38772b = null;
        }
    }
}
