package ik;

import nk.a;

public final class h extends a implements Runnable {
    private static final long serialVersionUID = 1811839108042568751L;

    public h(Runnable runnable) {
        super(runnable);
    }

    public void run() {
        this.f38772b = Thread.currentThread();
        try {
            this.f38771a.run();
            this.f38772b = null;
        } catch (Throwable th2) {
            this.f38772b = null;
            lazySet(a.f38769c);
            a.p(th2);
        }
    }
}
