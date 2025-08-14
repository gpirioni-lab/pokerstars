package ln;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

final class v1 extends m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Function1<Throwable, Unit> f43836a;

    public v1(@NotNull Function1<? super Throwable, Unit> function1) {
        this.f43836a = function1;
    }

    public void i(Throwable th2) {
        this.f43836a.invoke(th2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Throwable) obj);
        return Unit.f39065a;
    }

    @NotNull
    public String toString() {
        return "InvokeOnCancel[" + q0.a(this.f43836a) + '@' + q0.b(this) + ']';
    }
}
