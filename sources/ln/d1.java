package ln;

import java.util.concurrent.Future;
import org.jetbrains.annotations.NotNull;

final class d1 implements e1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Future<?> f43739a;

    public d1(@NotNull Future<?> future) {
        this.f43739a = future;
    }

    public void dispose() {
        this.f43739a.cancel(false);
    }

    @NotNull
    public String toString() {
        return "DisposableFutureHandle[" + this.f43739a + ']';
    }
}
