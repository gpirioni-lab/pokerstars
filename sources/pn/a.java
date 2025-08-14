package pn;

import java.util.concurrent.CancellationException;
import on.g;
import org.jetbrains.annotations.NotNull;

public final class a extends CancellationException {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final transient g<?> f45603a;

    public a(@NotNull g<?> gVar) {
        super("Flow was aborted, no more elements needed");
        this.f45603a = gVar;
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
