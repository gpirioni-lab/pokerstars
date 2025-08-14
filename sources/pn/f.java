package pn;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.t0;
import on.g;
import org.jetbrains.annotations.NotNull;
import qn.l0;

public final class f {
    /* JADX INFO: finally extract failed */
    public static final <T, V> Object b(@NotNull CoroutineContext coroutineContext, V v10, @NotNull Object obj, @NotNull Function2<? super V, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        Object c10 = l0.c(coroutineContext, obj);
        try {
            Object invoke = ((Function2) t0.f(function2, 2)).invoke(v10, new x(dVar, coroutineContext));
            l0.a(coroutineContext, c10);
            if (invoke == d.f()) {
                h.c(dVar);
            }
            return invoke;
        } catch (Throwable th2) {
            l0.a(coroutineContext, c10);
            throw th2;
        }
    }

    public static /* synthetic */ Object c(CoroutineContext coroutineContext, Object obj, Object obj2, Function2 function2, d dVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = l0.b(coroutineContext);
        }
        return b(coroutineContext, obj, obj2, function2, dVar);
    }

    /* access modifiers changed from: private */
    public static final <T> g<T> d(g<? super T> gVar, CoroutineContext coroutineContext) {
        boolean z10;
        if (gVar instanceof w) {
            z10 = true;
        } else {
            z10 = gVar instanceof r;
        }
        if (z10) {
            return gVar;
        }
        return new z(gVar, coroutineContext);
    }
}
