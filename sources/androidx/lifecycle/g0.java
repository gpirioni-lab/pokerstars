package androidx.lifecycle;

import kotlin.coroutines.CoroutineContext;
import ln.c1;
import ln.j0;
import org.jetbrains.annotations.NotNull;

public final class g0 extends j0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final i f5922b = new i();

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        this.f5922b.c(coroutineContext, runnable);
    }

    public boolean Z0(@NotNull CoroutineContext coroutineContext) {
        if (c1.c().b1().Z0(coroutineContext)) {
            return true;
        }
        return !this.f5922b.b();
    }
}
