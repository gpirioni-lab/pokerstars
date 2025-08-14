package on;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

final class a0<T> extends a<T> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function2<g<? super T>, d<? super Unit>, Object> f44367a;

    public a0(@NotNull Function2<? super g<? super T>, ? super d<? super Unit>, ? extends Object> function2) {
        this.f44367a = function2;
    }

    public Object collectSafely(@NotNull g<? super T> gVar, @NotNull d<? super Unit> dVar) {
        Object invoke = this.f44367a.invoke(gVar, dVar);
        return invoke == d.f() ? invoke : Unit.f39065a;
    }
}
