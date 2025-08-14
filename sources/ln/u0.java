package ln;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import org.jetbrains.annotations.NotNull;

class u0<T> extends a<T> implements t0<T> {
    public u0(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    static /* synthetic */ <T> Object V0(u0<T> u0Var, d<? super T> dVar) {
        Object F = u0Var.F(dVar);
        Object unused = d.f();
        return F;
    }

    public Object L(@NotNull d<? super T> dVar) {
        return V0(this, dVar);
    }

    public T m() {
        return U();
    }
}
