package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.checker.i;
import kotlin.reflect.jvm.internal.impl.types.p;
import org.jetbrains.annotations.NotNull;

public final class s0 {
    public static final a a(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        if (N0 instanceof a) {
            return (a) N0;
        }
        return null;
    }

    public static final o0 b(@NotNull g0 g0Var) {
        a a10 = a(g0Var);
        if (a10 != null) {
            return a10.W0();
        }
        return null;
    }

    public static final boolean c(@NotNull g0 g0Var) {
        return g0Var.N0() instanceof p;
    }

    private static final f0 d(f0 f0Var) {
        g0 g0Var;
        Collection<g0> i10 = f0Var.i();
        ArrayList arrayList = new ArrayList(s.u(i10, 10));
        Iterator<T> it = i10.iterator();
        boolean z10 = false;
        while (true) {
            g0Var = null;
            if (!it.hasNext()) {
                break;
            }
            g0 next = it.next();
            if (r1.l(next)) {
                next = f(next.N0(), false, 1, (Object) null);
                z10 = true;
            }
            arrayList.add(next);
        }
        if (!z10) {
            return null;
        }
        g0 d10 = f0Var.d();
        if (d10 != null) {
            if (r1.l(d10)) {
                d10 = f(d10.N0(), false, 1, (Object) null);
            }
            g0Var = d10;
        }
        return new f0(arrayList).h(g0Var);
    }

    @NotNull
    public static final u1 e(@NotNull u1 u1Var, boolean z10) {
        p c10 = p.a.c(p.f43113d, u1Var, z10, false, 4, (Object) null);
        if (c10 != null) {
            return c10;
        }
        o0 g10 = g(u1Var);
        if (g10 != null) {
            return g10;
        }
        return u1Var.O0(false);
    }

    public static /* synthetic */ u1 f(u1 u1Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return e(u1Var, z10);
    }

    private static final o0 g(g0 g0Var) {
        f0 f0Var;
        f0 d10;
        f1 K0 = g0Var.K0();
        if (K0 instanceof f0) {
            f0Var = (f0) K0;
        } else {
            f0Var = null;
        }
        if (f0Var == null || (d10 = d(f0Var)) == null) {
            return null;
        }
        return d10.c();
    }

    @NotNull
    public static final o0 h(@NotNull o0 o0Var, boolean z10) {
        p c10 = p.a.c(p.f43113d, o0Var, z10, false, 4, (Object) null);
        if (c10 != null) {
            return c10;
        }
        o0 g10 = g(o0Var);
        if (g10 == null) {
            return o0Var.R0(false);
        }
        return g10;
    }

    public static /* synthetic */ o0 i(o0 o0Var, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return h(o0Var, z10);
    }

    @NotNull
    public static final o0 j(@NotNull o0 o0Var, @NotNull o0 o0Var2) {
        if (i0.a(o0Var)) {
            return o0Var;
        }
        return new a(o0Var, o0Var2);
    }

    @NotNull
    public static final i k(@NotNull i iVar) {
        return new i(iVar.T0(), iVar.K0(), iVar.V0(), iVar.J0(), iVar.L0(), true);
    }
}
