package ln;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import qn.h;

public final class l0 {
    public static final void a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        try {
            k0 k0Var = (k0) coroutineContext.get(k0.f43805b0);
            if (k0Var != null) {
                k0Var.handleException(coroutineContext, th2);
            } else {
                h.a(coroutineContext, th2);
            }
        } catch (Throwable th3) {
            h.a(coroutineContext, b(th2, th3));
        }
    }

    @NotNull
    public static final Throwable b(@NotNull Throwable th2, @NotNull Throwable th3) {
        if (th2 == th3) {
            return th2;
        }
        RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
        f.a(runtimeException, th2);
        return runtimeException;
    }
}
