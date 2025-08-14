package androidx.lifecycle;

import java.io.Closeable;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import ln.m0;
import org.jetbrains.annotations.NotNull;

public final class d implements Closeable, m0 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final CoroutineContext f5921a;

    public d(@NotNull CoroutineContext coroutineContext) {
        this.f5921a = coroutineContext;
    }

    @NotNull
    public CoroutineContext W() {
        return this.f5921a;
    }

    public void close() {
        e2.d(W(), (CancellationException) null, 1, (Object) null);
    }
}
