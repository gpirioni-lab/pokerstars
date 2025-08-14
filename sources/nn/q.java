package nn;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import ln.l0;
import nn.u;
import org.jetbrains.annotations.NotNull;

final class q<E> extends e<E> implements r<E> {
    public q(@NotNull CoroutineContext coroutineContext, @NotNull d<E> dVar) {
        super(coroutineContext, dVar, true, true);
    }

    /* access modifiers changed from: protected */
    public void R0(@NotNull Throwable th2, boolean z10) {
        if (!W0().s(th2) && !z10) {
            l0.a(getContext(), th2);
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: X0 */
    public void S0(@NotNull Unit unit) {
        u.a.a(W0(), (Throwable) null, 1, (Object) null);
    }

    public /* bridge */ /* synthetic */ u d() {
        return V0();
    }

    public boolean isActive() {
        return super.isActive();
    }
}
