package pn;

import java.util.concurrent.CancellationException;
import org.jetbrains.annotations.NotNull;

public final class j extends CancellationException {
    public j() {
        super("Child of the scoped flow was cancelled");
    }

    @NotNull
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
