package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

public final class i {
    @NotNull
    public static final <T> t0<T> a(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, @NotNull o0 o0Var, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2) {
        return k.a(m0Var, coroutineContext, o0Var, function2);
    }

    @NotNull
    public static final y1 c(@NotNull m0 m0Var, @NotNull CoroutineContext coroutineContext, @NotNull o0 o0Var, @NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
        return k.c(m0Var, coroutineContext, o0Var, function2);
    }

    public static final <T> T e(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2) throws InterruptedException {
        return j.a(coroutineContext, function2);
    }

    public static final <T> Object g(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2, @NotNull d<? super T> dVar) {
        return k.e(coroutineContext, function2, dVar);
    }
}
