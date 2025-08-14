package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.e;
import kotlin.coroutines.jvm.internal.h;
import org.jetbrains.annotations.NotNull;

public final class w0 {
    public static final Object a(long j10, @NotNull d<? super Unit> dVar) {
        if (j10 <= 0) {
            return Unit.f39065a;
        }
        p pVar = new p(c.d(dVar), 1);
        pVar.C();
        if (j10 < Long.MAX_VALUE) {
            b(pVar.getContext()).J0(j10, pVar);
        }
        Object z10 = pVar.z();
        if (z10 == d.f()) {
            h.c(dVar);
        }
        if (z10 == d.f()) {
            return z10;
        }
        return Unit.f39065a;
    }

    @NotNull
    public static final v0 b(@NotNull CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(e.V);
        v0 v0Var = element instanceof v0 ? (v0) element : null;
        return v0Var == null ? s0.a() : v0Var;
    }
}
