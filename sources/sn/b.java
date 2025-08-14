package sn;

import java.util.concurrent.Executor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.g;
import ln.j0;
import ln.o1;
import org.jetbrains.annotations.NotNull;
import qn.i0;

public final class b extends o1 implements Executor {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final b f46445c = new b();
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final j0 f46446d = m.f46466b.a1(k0.e("kotlinx.coroutines.io.parallelism", m.d(64, i0.a()), 0, 0, 12, (Object) null));

    private b() {
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        f46446d.X0(coroutineContext, runnable);
    }

    public void Y0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        f46446d.Y0(coroutineContext, runnable);
    }

    @NotNull
    public j0 a1(int i10) {
        return m.f46466b.a1(i10);
    }

    public void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    public void execute(@NotNull Runnable runnable) {
        X0(g.f39114a, runnable);
    }

    @NotNull
    public String toString() {
        return "Dispatchers.IO";
    }
}
