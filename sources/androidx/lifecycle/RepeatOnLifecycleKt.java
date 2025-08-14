package androidx.lifecycle;

import androidx.lifecycle.m;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import ln.m0;
import ln.n0;
import org.jetbrains.annotations.NotNull;

public final class RepeatOnLifecycleKt {
    public static final Object a(@NotNull m mVar, @NotNull m.b bVar, @NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, @NotNull d<? super Unit> dVar) {
        boolean z10;
        if (bVar != m.b.INITIALIZED) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        } else if (mVar.b() == m.b.DESTROYED) {
            return Unit.f39065a;
        } else {
            Object f10 = n0.f(new RepeatOnLifecycleKt$repeatOnLifecycle$3(mVar, bVar, function2, (d<? super RepeatOnLifecycleKt$repeatOnLifecycle$3>) null), dVar);
            if (f10 == d.f()) {
                return f10;
            }
            return Unit.f39065a;
        }
    }

    public static final Object b(@NotNull v vVar, @NotNull m.b bVar, @NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2, @NotNull d<? super Unit> dVar) {
        Object a10 = a(vVar.getLifecycle(), bVar, function2, dVar);
        return a10 == d.f() ? a10 : Unit.f39065a;
    }
}
