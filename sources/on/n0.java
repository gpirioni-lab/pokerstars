package on;

import kotlin.coroutines.CoroutineContext;
import nn.a;
import org.jetbrains.annotations.NotNull;
import pn.s;
import qn.h0;

public final class n0 {
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final h0 f44479a = new h0("NONE");
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final h0 f44480b = new h0("PENDING");

    @NotNull
    public static final <T> x<T> a(T t10) {
        if (t10 == null) {
            t10 = s.f45672a;
        }
        return new m0(t10);
    }

    @NotNull
    public static final <T> f<T> d(@NotNull l0<? extends T> l0Var, @NotNull CoroutineContext coroutineContext, int i10, @NotNull a aVar) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < 2) {
            z10 = true;
        }
        if ((z10 || i10 == -2) && aVar == a.DROP_OLDEST) {
            return l0Var;
        }
        return d0.e(l0Var, coroutineContext, i10, aVar);
    }
}
