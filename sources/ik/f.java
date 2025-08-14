package ik;

import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import rj.m;
import uj.b;
import yj.a;
import yj.c;

public class f extends m.c {

    /* renamed from: a  reason: collision with root package name */
    private final ScheduledExecutorService f38814a;

    /* renamed from: b  reason: collision with root package name */
    volatile boolean f38815b;

    public f(ThreadFactory threadFactory) {
        this.f38814a = k.a(threadFactory);
    }

    public b b(Runnable runnable) {
        return c(runnable, 0, (TimeUnit) null);
    }

    public b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (this.f38815b) {
            return c.INSTANCE;
        }
        return e(runnable, j10, timeUnit, (a) null);
    }

    public void dispose() {
        if (!this.f38815b) {
            this.f38815b = true;
            this.f38814a.shutdownNow();
        }
    }

    public j e(Runnable runnable, long j10, TimeUnit timeUnit, a aVar) {
        Future future;
        j jVar = new j(nk.a.r(runnable), aVar);
        if (aVar != null && !aVar.b(jVar)) {
            return jVar;
        }
        if (j10 <= 0) {
            try {
                future = this.f38814a.submit(jVar);
            } catch (RejectedExecutionException e10) {
                if (aVar != null) {
                    aVar.c(jVar);
                }
                nk.a.p(e10);
            }
        } else {
            future = this.f38814a.schedule(jVar, j10, timeUnit);
        }
        jVar.a(future);
        return jVar;
    }

    public b f(Runnable runnable, long j10, TimeUnit timeUnit) {
        Future future;
        i iVar = new i(nk.a.r(runnable));
        if (j10 <= 0) {
            try {
                future = this.f38814a.submit(iVar);
            } catch (RejectedExecutionException e10) {
                nk.a.p(e10);
                return c.INSTANCE;
            }
        } else {
            future = this.f38814a.schedule(iVar, j10, timeUnit);
        }
        iVar.a(future);
        return iVar;
    }

    public b g(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        Future future;
        Runnable r10 = nk.a.r(runnable);
        if (j11 <= 0) {
            c cVar = new c(r10, this.f38814a);
            if (j10 <= 0) {
                try {
                    future = this.f38814a.submit(cVar);
                } catch (RejectedExecutionException e10) {
                    nk.a.p(e10);
                    return c.INSTANCE;
                }
            } else {
                future = this.f38814a.schedule(cVar, j10, timeUnit);
            }
            cVar.b(future);
            return cVar;
        }
        h hVar = new h(r10);
        try {
            hVar.a(this.f38814a.scheduleAtFixedRate(hVar, j10, j11, timeUnit));
            return hVar;
        } catch (RejectedExecutionException e11) {
            nk.a.p(e11);
            return c.INSTANCE;
        }
    }

    public void h() {
        if (!this.f38815b) {
            this.f38815b = true;
            this.f38814a.shutdown();
        }
    }

    public boolean isDisposed() {
        return this.f38815b;
    }
}
