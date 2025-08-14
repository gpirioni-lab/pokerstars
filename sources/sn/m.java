package sn;

import kotlin.coroutines.CoroutineContext;
import ln.j0;
import org.jetbrains.annotations.NotNull;
import qn.p;

final class m extends j0 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final m f46466b = new m();

    private m() {
    }

    public void X0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        c.f46447h.c1(runnable, l.f46465h, false);
    }

    public void Y0(@NotNull CoroutineContext coroutineContext, @NotNull Runnable runnable) {
        c.f46447h.c1(runnable, l.f46465h, true);
    }

    @NotNull
    public j0 a1(int i10) {
        p.a(i10);
        if (i10 >= l.f46461d) {
            return this;
        }
        return super.a1(i10);
    }
}
