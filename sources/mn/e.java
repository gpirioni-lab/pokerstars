package mn;

import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ln.e1;
import ln.k2;
import ln.v0;
import org.jetbrains.annotations.NotNull;

public abstract class e extends k2 implements v0 {
    private e() {
    }

    public /* synthetic */ e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    @NotNull
    public e1 W(long j10, @NotNull Runnable runnable, @NotNull CoroutineContext coroutineContext) {
        return v0.a.a(this, j10, runnable, coroutineContext);
    }
}
