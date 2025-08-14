package ln;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;

public final class q1 {
    @NotNull
    public static final j0 a(@NotNull Executor executor) {
        j0 j0Var;
        b1 b1Var = executor instanceof b1 ? (b1) executor : null;
        return (b1Var == null || (j0Var = b1Var.f43722a) == null) ? new p1(executor) : j0Var;
    }

    @NotNull
    public static final o1 b(@NotNull ExecutorService executorService) {
        return new p1(executorService);
    }
}
