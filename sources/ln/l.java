package ln;

import java.util.concurrent.Future;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

final class l extends m {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final Future<?> f43807a;

    public l(@NotNull Future<?> future) {
        this.f43807a = future;
    }

    public void i(Throwable th2) {
        if (th2 != null) {
            this.f43807a.cancel(false);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        i((Throwable) obj);
        return Unit.f39065a;
    }

    @NotNull
    public String toString() {
        return "CancelFutureOnCancel[" + this.f43807a + ']';
    }
}
