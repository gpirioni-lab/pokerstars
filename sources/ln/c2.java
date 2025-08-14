package ln;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public final class c2 {
    @NotNull
    public static final a0 a(y1 y1Var) {
        return e2.a(y1Var);
    }

    public static final void c(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        e2.c(coroutineContext, cancellationException);
    }

    public static final void e(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        e2.e(coroutineContext, cancellationException);
    }

    public static final void g(@NotNull o<?> oVar, @NotNull Future<?> future) {
        d2.a(oVar, future);
    }

    @NotNull
    public static final e1 h(@NotNull y1 y1Var, @NotNull e1 e1Var) {
        return e2.g(y1Var, e1Var);
    }

    public static final void i(@NotNull CoroutineContext coroutineContext) {
        e2.h(coroutineContext);
    }

    public static final void j(@NotNull y1 y1Var) {
        e2.i(y1Var);
    }

    public static final boolean k(@NotNull CoroutineContext coroutineContext) {
        return e2.j(coroutineContext);
    }
}
