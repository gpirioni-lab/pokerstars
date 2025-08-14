package ik;

import androidx.camera.view.h;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicReference;
import uj.b;
import zj.a;

final class c implements Callable<Void>, b {

    /* renamed from: f  reason: collision with root package name */
    static final FutureTask<Void> f38787f = new FutureTask<>(a.f40983b, (Object) null);

    /* renamed from: a  reason: collision with root package name */
    final Runnable f38788a;

    /* renamed from: b  reason: collision with root package name */
    final AtomicReference<Future<?>> f38789b = new AtomicReference<>();

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<Future<?>> f38790c = new AtomicReference<>();

    /* renamed from: d  reason: collision with root package name */
    final ExecutorService f38791d;

    /* renamed from: e  reason: collision with root package name */
    Thread f38792e;

    c(Runnable runnable, ExecutorService executorService) {
        this.f38788a = runnable;
        this.f38791d = executorService;
    }

    /* renamed from: a */
    public Void call() throws Exception {
        this.f38792e = Thread.currentThread();
        try {
            this.f38788a.run();
            c(this.f38791d.submit(this));
            this.f38792e = null;
        } catch (Throwable th2) {
            this.f38792e = null;
            nk.a.p(th2);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void b(Future<?> future) {
        Future future2;
        boolean z10;
        do {
            future2 = this.f38790c.get();
            if (future2 == f38787f) {
                if (this.f38792e != Thread.currentThread()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                future.cancel(z10);
                return;
            }
        } while (!h.a(this.f38790c, future2, future));
    }

    /* access modifiers changed from: package-private */
    public void c(Future<?> future) {
        Future future2;
        boolean z10;
        do {
            future2 = this.f38789b.get();
            if (future2 == f38787f) {
                if (this.f38792e != Thread.currentThread()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                future.cancel(z10);
                return;
            }
        } while (!h.a(this.f38789b, future2, future));
    }

    public void dispose() {
        boolean z10;
        AtomicReference<Future<?>> atomicReference = this.f38790c;
        Future future = f38787f;
        Future andSet = atomicReference.getAndSet(future);
        boolean z11 = true;
        if (!(andSet == null || andSet == future)) {
            if (this.f38792e != Thread.currentThread()) {
                z10 = true;
            } else {
                z10 = false;
            }
            andSet.cancel(z10);
        }
        Future andSet2 = this.f38789b.getAndSet(future);
        if (andSet2 != null && andSet2 != future) {
            if (this.f38792e == Thread.currentThread()) {
                z11 = false;
            }
            andSet2.cancel(z11);
        }
    }

    public boolean isDisposed() {
        return this.f38790c.get() == f38787f;
    }
}
