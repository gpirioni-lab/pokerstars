package ln;

import org.jetbrains.annotations.NotNull;
import qn.h0;
import qn.m0;

public final class x2 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final x2 f43840a = new x2();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final ThreadLocal<i1> f43841b = m0.a(new h0("ThreadLocalEventLoop"));

    private x2() {
    }

    public final i1 a() {
        return f43841b.get();
    }

    @NotNull
    public final i1 b() {
        ThreadLocal<i1> threadLocal = f43841b;
        i1 i1Var = threadLocal.get();
        if (i1Var != null) {
            return i1Var;
        }
        i1 a10 = l1.a();
        threadLocal.set(a10);
        return a10;
    }

    public final void c() {
        f43841b.set((Object) null);
    }

    public final void d(@NotNull i1 i1Var) {
        f43841b.set(i1Var);
    }
}
