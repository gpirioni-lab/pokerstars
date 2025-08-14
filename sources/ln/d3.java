package ln;

import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public final class d3 extends j0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final d3 f43740b = new d3();

    private d3() {
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        h3 h3Var = (h3) coroutineContext.get(h3.f43783b);
        if (h3Var != null) {
            h3Var.f43784a = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    public boolean Z0(@NotNull CoroutineContext coroutineContext) {
        return false;
    }

    @NotNull
    public j0 a1(int i10) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @NotNull
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
