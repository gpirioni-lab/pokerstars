package qn;

import kotlin.coroutines.CoroutineContext;
import ln.k0;
import ln.l0;
import org.jetbrains.annotations.NotNull;

public final class h {
    public static final void a(@NotNull CoroutineContext coroutineContext, @NotNull Throwable th2) {
        for (k0 handleException : g.a()) {
            try {
                handleException.handleException(coroutineContext, th2);
            } catch (Throwable th3) {
                g.b(l0.b(th2, th3));
            }
        }
        try {
            f.a(th2, new i(coroutineContext));
        } catch (Throwable unused) {
        }
        g.b(th2);
    }
}
