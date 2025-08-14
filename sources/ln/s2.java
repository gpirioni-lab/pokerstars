package ln;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

final class s2 implements Runnable {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final j0 f43831a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final o<Unit> f43832b;

    public s2(@NotNull j0 j0Var, @NotNull o<? super Unit> oVar) {
        this.f43831a = j0Var;
        this.f43832b = oVar;
    }

    public void run() {
        this.f43832b.o(this.f43831a, Unit.f39065a);
    }
}
