package ln;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

final class f1 extends m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final e1 f43750a;

    public f1(@NotNull e1 e1Var) {
        this.f43750a = e1Var;
    }

    public void i(Throwable th2) {
        this.f43750a.dispose();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Throwable) obj);
        return Unit.f39065a;
    }

    @NotNull
    public String toString() {
        return "DisposeOnCancel[" + this.f43750a + ']';
    }
}
