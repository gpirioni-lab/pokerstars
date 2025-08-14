package ln;

import java.util.concurrent.Executor;
import kotlin.coroutines.g;
import org.jetbrains.annotations.NotNull;

final class b1 implements Executor {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final j0 f43722a;

    public void execute(@NotNull Runnable runnable) {
        j0 j0Var = this.f43722a;
        g gVar = g.f39114a;
        if (j0Var.Z0(gVar)) {
            this.f43722a.X0(gVar, runnable);
        } else {
            runnable.run();
        }
    }

    @NotNull
    public String toString() {
        return this.f43722a.toString();
    }
}
