package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class l extends d0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private d0 f44240a;

    public l(@NotNull d0 d0Var) {
        this.f44240a = d0Var;
    }

    @NotNull
    public final d0 a() {
        return this.f44240a;
    }

    @NotNull
    public final l b(@NotNull d0 d0Var) {
        this.f44240a = d0Var;
        return this;
    }

    @NotNull
    public d0 clearDeadline() {
        return this.f44240a.clearDeadline();
    }

    @NotNull
    public d0 clearTimeout() {
        return this.f44240a.clearTimeout();
    }

    public long deadlineNanoTime() {
        return this.f44240a.deadlineNanoTime();
    }

    public boolean hasDeadline() {
        return this.f44240a.hasDeadline();
    }

    public void throwIfReached() throws IOException {
        this.f44240a.throwIfReached();
    }

    @NotNull
    public d0 timeout(long j10, @NotNull TimeUnit timeUnit) {
        return this.f44240a.timeout(j10, timeUnit);
    }

    public long timeoutNanos() {
        return this.f44240a.timeoutNanos();
    }

    @NotNull
    public d0 deadlineNanoTime(long j10) {
        return this.f44240a.deadlineNanoTime(j10);
    }
}
