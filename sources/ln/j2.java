package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.d;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import rn.a;

final class j2 extends t2 {
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final d<Unit> f43804d;

    public j2(@NotNull CoroutineContext coroutineContext, @NotNull Function2<? super m0, ? super d<? super Unit>, ? extends Object> function2) {
        super(coroutineContext, false);
        this.f43804d = c.b(function2, this, this);
    }

    /* access modifiers changed from: protected */
    public void B0() {
        a.b(this.f43804d, this);
    }
}
