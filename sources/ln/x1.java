package ln;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class x1 extends f2 {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Function1<Throwable, Unit> f43839e;

    public x1(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f43839e = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        v((Throwable) obj);
        return Unit.f39065a;
    }

    public void v(Throwable th2) {
        this.f43839e.invoke(th2);
    }
}
