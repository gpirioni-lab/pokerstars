package ik;

import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import uj.b;

abstract class a extends AtomicReference<Future<?>> implements b {

    /* renamed from: c  reason: collision with root package name */
    protected static final FutureTask<Void> f38769c;

    /* renamed from: d  reason: collision with root package name */
    protected static final FutureTask<Void> f38770d;
    private static final long serialVersionUID = 1811839108042568751L;

    /* renamed from: a  reason: collision with root package name */
    protected final Runnable f38771a;

    /* renamed from: b  reason: collision with root package name */
    protected Thread f38772b;

    static {
        Runnable runnable = zj.a.f40983b;
        f38769c = new FutureTask<>(runnable, (Object) null);
        f38770d = new FutureTask<>(runnable, (Object) null);
    }

    a(Runnable runnable) {
        this.f38771a = runnable;
    }

    public final void a(Future<?> future) {
        Future future2;
        boolean z10;
        do {
            future2 = (Future) get();
            if (future2 != f38769c) {
                if (future2 == f38770d) {
                    if (this.f38772b != Thread.currentThread()) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    future.cancel(z10);
                    return;
                }
            } else {
                return;
            }
        } while (!compareAndSet(future2, future));
    }

    public final void dispose() {
        FutureTask<Void> futureTask;
        boolean z10;
        Future future = (Future) get();
        if (future != f38769c && future != (futureTask = f38770d) && compareAndSet(future, futureTask) && future != null) {
            if (this.f38772b != Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            future.cancel(z10);
        }
    }

    public final boolean isDisposed() {
        Future future = (Future) get();
        if (future == f38769c || future == f38770d) {
            return true;
        }
        return false;
    }
}
