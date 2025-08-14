package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

class t2 extends a<Unit> {
    public t2(@NotNull CoroutineContext coroutineContext, boolean z10) {
        super(coroutineContext, true, z10);
    }

    /* access modifiers changed from: protected */
    public boolean k0(@NotNull Throwable th2) {
        l0.a(getContext(), th2);
        return true;
    }
}
