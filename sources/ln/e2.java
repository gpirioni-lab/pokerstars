package ln;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

final /* synthetic */ class e2 {
    @NotNull
    public static final a0 a(y1 y1Var) {
        return new b2(y1Var);
    }

    public static /* synthetic */ a0 b(y1 y1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            y1Var = null;
        }
        return c2.a(y1Var);
    }

    public static final void c(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        y1 y1Var = (y1) coroutineContext.get(y1.f43843c0);
        if (y1Var != null) {
            y1Var.a(cancellationException);
        }
    }

    public static /* synthetic */ void d(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c2.c(coroutineContext, cancellationException);
    }

    public static final void e(@NotNull CoroutineContext coroutineContext, CancellationException cancellationException) {
        Sequence<y1> children;
        y1 y1Var = (y1) coroutineContext.get(y1.f43843c0);
        if (y1Var != null && (children = y1Var.getChildren()) != null) {
            for (y1 a10 : children) {
                a10.a(cancellationException);
            }
        }
    }

    public static /* synthetic */ void f(CoroutineContext coroutineContext, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        c2.e(coroutineContext, cancellationException);
    }

    @NotNull
    public static final e1 g(@NotNull y1 y1Var, @NotNull e1 e1Var) {
        return y1Var.V(new g1(e1Var));
    }

    public static final void h(@NotNull CoroutineContext coroutineContext) {
        y1 y1Var = (y1) coroutineContext.get(y1.f43843c0);
        if (y1Var != null) {
            c2.j(y1Var);
        }
    }

    public static final void i(@NotNull y1 y1Var) {
        if (!y1Var.isActive()) {
            throw y1Var.D();
        }
    }

    public static final boolean j(@NotNull CoroutineContext coroutineContext) {
        y1 y1Var = (y1) coroutineContext.get(y1.f43843c0);
        if (y1Var != null) {
            return y1Var.isActive();
        }
        return true;
    }
}
