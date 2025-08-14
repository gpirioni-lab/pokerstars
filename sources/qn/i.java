package qn;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public final class i extends RuntimeException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final transient CoroutineContext f45854a;

    public i(@NotNull CoroutineContext coroutineContext) {
        this.f45854a = coroutineContext;
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @NotNull
    public String getLocalizedMessage() {
        return this.f45854a.toString();
    }
}
