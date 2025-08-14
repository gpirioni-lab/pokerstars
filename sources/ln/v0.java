package ln;

import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

public interface v0 {

    public static final class a {
        @NotNull
        public static e1 a(@NotNull v0 v0Var, long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
            return s0.a().W(j10, runnable, coroutineContext);
        }
    }

    void J0(long j10, @NotNull o<? super Unit> oVar);

    @NotNull
    e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext);
}
