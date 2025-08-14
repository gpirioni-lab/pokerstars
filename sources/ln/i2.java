package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import rn.a;

final class i2<T> extends u0<T> {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d<Unit> f43792d;

    public i2(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super T>, ? extends Object> function2) {
        super(coroutineContext, false);
        this.f43792d = c.b(function2, this, this);
    }

    /* access modifiers changed from: protected */
    public void B0() {
        a.b(this.f43792d, this);
    }
}
