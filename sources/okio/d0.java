package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.jetbrains.annotations.NotNull;

public class d0 {
    @NotNull
    public static final b Companion = new b((DefaultConstructorMarker) null);
    @NotNull
    public static final d0 NONE = new a();
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    public static final class a extends d0 {
        a() {
        }

        @NotNull
        public d0 deadlineNanoTime(long j10) {
            return this;
        }

        public void throwIfReached() {
        }

        @NotNull
        public d0 timeout(long j10, @NotNull TimeUnit timeUnit) {
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(long j10, long j11) {
            return (j10 != 0 && (j11 == 0 || j10 < j11)) ? j10 : j11;
        }
    }

    public final void awaitSignal(@NotNull Condition condition) throws InterruptedIOException {
        try {
            boolean hasDeadline2 = hasDeadline();
            long timeoutNanos2 = timeoutNanos();
            long j10 = 0;
            if (hasDeadline2 || timeoutNanos2 != 0) {
                long nanoTime = System.nanoTime();
                if (hasDeadline2 && timeoutNanos2 != 0) {
                    timeoutNanos2 = Math.min(timeoutNanos2, deadlineNanoTime() - nanoTime);
                } else if (hasDeadline2) {
                    timeoutNanos2 = deadlineNanoTime() - nanoTime;
                }
                if (timeoutNanos2 > 0) {
                    condition.await(timeoutNanos2, TimeUnit.NANOSECONDS);
                    j10 = System.nanoTime() - nanoTime;
                }
                if (j10 >= timeoutNanos2) {
                    throw new InterruptedIOException("timeout");
                }
                return;
            }
            condition.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    @NotNull
    public d0 clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    @NotNull
    public d0 clearTimeout() {
        this.timeoutNanos = 0;
        return this;
    }

    @NotNull
    public final d0 deadline(long j10, @NotNull TimeUnit timeUnit) {
        boolean z10;
        if (j10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return deadlineNanoTime(System.nanoTime() + timeUnit.toNanos(j10));
        }
        throw new IllegalArgumentException(("duration <= 0: " + j10).toString());
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(@NotNull d0 d0Var, @NotNull Function0<? extends T> function0) {
        long timeoutNanos2 = timeoutNanos();
        long a10 = Companion.a(d0Var.timeoutNanos(), timeoutNanos());
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(a10, timeUnit);
        if (hasDeadline()) {
            long deadlineNanoTime2 = deadlineNanoTime();
            if (d0Var.hasDeadline()) {
                deadlineNanoTime(Math.min(deadlineNanoTime(), d0Var.deadlineNanoTime()));
            }
            try {
                T invoke = function0.invoke();
                q.b(1);
                timeout(timeoutNanos2, timeUnit);
                if (d0Var.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime2);
                }
                q.a(1);
                return invoke;
            } catch (Throwable th2) {
                q.b(1);
                timeout(timeoutNanos2, TimeUnit.NANOSECONDS);
                if (d0Var.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime2);
                }
                q.a(1);
                throw th2;
            }
        } else {
            if (d0Var.hasDeadline()) {
                deadlineNanoTime(d0Var.deadlineNanoTime());
            }
            try {
                T invoke2 = function0.invoke();
                q.b(1);
                timeout(timeoutNanos2, timeUnit);
                if (d0Var.hasDeadline()) {
                    clearDeadline();
                }
                q.a(1);
                return invoke2;
            } catch (Throwable th3) {
                q.b(1);
                timeout(timeoutNanos2, TimeUnit.NANOSECONDS);
                if (d0Var.hasDeadline()) {
                    clearDeadline();
                }
                q.a(1);
                throw th3;
            }
        }
    }

    public void throwIfReached() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        } else if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    @NotNull
    public d0 timeout(long j10, @NotNull TimeUnit timeUnit) {
        boolean z10;
        if (j10 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.timeoutNanos = timeUnit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public final void waitUntilNotified(@NotNull Object obj) throws InterruptedIOException {
        try {
            boolean hasDeadline2 = hasDeadline();
            long timeoutNanos2 = timeoutNanos();
            long j10 = 0;
            if (hasDeadline2 || timeoutNanos2 != 0) {
                long nanoTime = System.nanoTime();
                if (hasDeadline2 && timeoutNanos2 != 0) {
                    timeoutNanos2 = Math.min(timeoutNanos2, deadlineNanoTime() - nanoTime);
                } else if (hasDeadline2) {
                    timeoutNanos2 = deadlineNanoTime() - nanoTime;
                }
                if (timeoutNanos2 > 0) {
                    long j11 = timeoutNanos2 / 1000000;
                    Long.signum(j11);
                    obj.wait(j11, (int) (timeoutNanos2 - (1000000 * j11)));
                    j10 = System.nanoTime() - nanoTime;
                }
                if (j10 >= timeoutNanos2) {
                    throw new InterruptedIOException("timeout");
                }
                return;
            }
            obj.wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    @NotNull
    public d0 deadlineNanoTime(long j10) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j10;
        return this;
    }
}
