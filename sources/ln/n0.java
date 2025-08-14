package ln;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import qn.d0;
import qn.f;
import rn.b;

public final class n0 {
    @NotNull
    public static final m0 a(@NotNull CoroutineContext coroutineContext) {
        if (coroutineContext.get(y1.f43843c0) == null) {
            coroutineContext = coroutineContext.plus(e2.b((y1) null, 1, (Object) null));
        }
        return new f(coroutineContext);
    }

    @NotNull
    public static final m0 b() {
        return new f(v2.b((y1) null, 1, (Object) null).plus(c1.c()));
    }

    public static final void c(@NotNull m0 m0Var, @NotNull String str, Throwable th2) {
        d(m0Var, n1.a(str, th2));
    }

    public static final void d(@NotNull m0 m0Var, CancellationException cancellationException) {
        y1 y1Var = (y1) m0Var.W().get(y1.f43843c0);
        if (y1Var != null) {
            y1Var.a(cancellationException);
            return;
        }
        throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + m0Var).toString());
    }

    public static /* synthetic */ void e(m0 m0Var, CancellationException cancellationException, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cancellationException = null;
        }
        d(m0Var, cancellationException);
    }

    public static final <R> Object f(@NotNull Function2<? super m0, ? super d<? super R>, ? extends Object> function2, @NotNull d<? super R> dVar) {
        d0 d0Var = new d0(dVar.getContext(), dVar);
        Object c10 = b.c(d0Var, d0Var, function2);
        if (c10 == d.f()) {
            h.c(dVar);
        }
        return c10;
    }

    public static final void g(@NotNull m0 m0Var) {
        c2.i(m0Var.W());
    }

    public static final boolean h(@NotNull m0 m0Var) {
        y1 y1Var = (y1) m0Var.W().get(y1.f43843c0);
        if (y1Var != null) {
            return y1Var.isActive();
        }
        return true;
    }
}
