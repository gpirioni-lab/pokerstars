package qn;

import kotlin.coroutines.CoroutineContext;
import ln.m0;
import org.jetbrains.annotations.NotNull;

public final class f implements m0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoroutineContext f45848a;

    public f(@NotNull CoroutineContext coroutineContext) {
        this.f45848a = coroutineContext;
    }

    @NotNull
    public CoroutineContext W() {
        return this.f45848a;
    }

    @NotNull
    public String toString() {
        return "CoroutineScope(coroutineContext=" + W() + ')';
    }
}
