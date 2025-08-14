package ik;

import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rj.m;
import uj.b;
import yj.c;

public final class l extends m {

    /* renamed from: d  reason: collision with root package name */
    static final g f38830d = new g("RxSingleScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx2.single-priority", 5).intValue())), true);

    /* renamed from: e  reason: collision with root package name */
    static final ScheduledExecutorService f38831e;

    /* renamed from: b  reason: collision with root package name */
    final ThreadFactory f38832b;

    /* renamed from: c  reason: collision with root package name */
    final AtomicReference<ScheduledExecutorService> f38833c;

    static final class a extends m.c {

        /* renamed from: a  reason: collision with root package name */
        final ScheduledExecutorService f38834a;

        /* renamed from: b  reason: collision with root package name */
        final uj.a f38835b = new uj.a();

        /* renamed from: c  reason: collision with root package name */
        volatile boolean f38836c;

        a(ScheduledExecutorService scheduledExecutorService) {
            this.f38834a = scheduledExecutorService;
        }

        public b c(Runnable runnable, long j10, TimeUnit timeUnit) {
            Future future;
            if (this.f38836c) {
                return c.INSTANCE;
            }
            j jVar = new j(nk.a.r(runnable), this.f38835b);
            this.f38835b.b(jVar);
            if (j10 <= 0) {
                try {
                    future = this.f38834a.submit(jVar);
                } catch (RejectedExecutionException e10) {
                    dispose();
                    nk.a.p(e10);
                    return c.INSTANCE;
                }
            } else {
                future = this.f38834a.schedule(jVar, j10, timeUnit);
            }
            jVar.a(future);
            return jVar;
        }

        public void dispose() {
            if (!this.f38836c) {
                this.f38836c = true;
                this.f38835b.dispose();
            }
        }

        public boolean isDisposed() {
            return this.f38836c;
        }
    }

    static {
        ScheduledExecutorService newScheduledThreadPool = Executors.newScheduledThreadPool(0);
        f38831e = newScheduledThreadPool;
        newScheduledThreadPool.shutdown();
    }

    public l() {
        this(f38830d);
    }

    static ScheduledExecutorService e(ThreadFactory threadFactory) {
        return k.a(threadFactory);
    }

    public m.c a() {
        return new a(this.f38833c.get());
    }

    public b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future future;
        i iVar = new i(nk.a.r(runnable));
        if (j10 <= 0) {
            try {
                future = this.f38833c.get().submit(iVar);
            } catch (RejectedExecutionException e10) {
                nk.a.p(e10);
                return c.INSTANCE;
            }
        } else {
            future = this.f38833c.get().schedule(iVar, j10, timeUnit);
        }
        iVar.a(future);
        return iVar;
    }

    public b d(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Future future;
        Runnable r10 = nk.a.r(runnable);
        if (j11 <= 0) {
            ScheduledExecutorService scheduledExecutorService = this.f38833c.get();
            c cVar = new c(r10, scheduledExecutorService);
            if (j10 <= 0) {
                try {
                    future = scheduledExecutorService.submit(cVar);
                } catch (RejectedExecutionException e10) {
                    nk.a.p(e10);
                    return c.INSTANCE;
                }
            } else {
                future = scheduledExecutorService.schedule(cVar, j10, timeUnit);
            }
            cVar.b(future);
            return cVar;
        }
        h hVar = new h(r10);
        try {
            hVar.a(this.f38833c.get().scheduleAtFixedRate(hVar, j10, j11, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e11) {
            nk.a.p(e11);
            return c.INSTANCE;
        }
    }

    public l(ThreadFactory threadFactory) {
        AtomicReference<ScheduledExecutorService> atomicReference = new AtomicReference<>();
        this.f38833c = atomicReference;
        this.f38832b = threadFactory;
        atomicReference.lazySet(e(threadFactory));
    }
}
