package ln;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import qn.c;

public final class p1 extends o1 implements v0 {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Executor f43820c;

    public p1(@NotNull Executor executor) {
        this.f43820c = executor;
        c.a(c1());
    }

    private final void b1(CoroutineContext coroutineContext, RejectedExecutionException rejectedExecutionException) {
        c2.c(coroutineContext, n1.a("The task was rejected", rejectedExecutionException));
    }

    private final ScheduledFuture<?> d1(ScheduledExecutorService scheduledExecutorService, Runnable runnable, CoroutineContext coroutineContext, long j10) {
        try {
            return scheduledExecutorService.schedule(runnable, j10, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e10) {
            b1(coroutineContext, e10);
            return null;
        }
    }

    public void J0(long j10, @NotNull o<? super Unit> oVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor c12 = c1();
        ScheduledFuture<?> scheduledFuture = null;
        if (c12 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) c12;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = d1(scheduledExecutorService, new s2(this, oVar), oVar.getContext(), j10);
        }
        if (scheduledFuture != null) {
            c2.g(oVar, scheduledFuture);
        } else {
            r0.f43823h.J0(j10, oVar);
        }
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        ScheduledExecutorService scheduledExecutorService;
        Executor c12 = c1();
        ScheduledFuture<?> scheduledFuture = null;
        if (c12 instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) c12;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            scheduledFuture = d1(scheduledExecutorService, runnable, coroutineContext, j10);
        }
        if (scheduledFuture != null) {
            return new d1(scheduledFuture);
        }
        return r0.f43823h.W(j10, runnable, coroutineContext);
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        try {
            Executor c12 = c1();
            c.a();
            c12.execute(runnable);
        } catch (RejectedExecutionException e10) {
            c.a();
            b1(coroutineContext, e10);
            c1.b().X0(coroutineContext, runnable);
        }
    }

    @NotNull
    public Executor c1() {
        return this.f43820c;
    }

    public void close() {
        Executor c12 = c1();
        ExecutorService executorService = c12 instanceof ExecutorService ? (ExecutorService) c12 : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof p1) && ((p1) obj).c1() == c1();
    }

    public int hashCode() {
        return System.identityHashCode(c1());
    }

    @NotNull
    public String toString() {
        return c1().toString();
    }
}
