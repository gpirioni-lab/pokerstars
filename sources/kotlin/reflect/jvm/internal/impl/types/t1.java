package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.r;

public final class t1 {
    public static final g0 a(@NotNull g0 g0Var) {
        if (g0Var instanceof s1) {
            return ((s1) g0Var).f0();
        }
        return null;
    }

    @NotNull
    public static final u1 b(@NotNull u1 u1Var, @NotNull g0 g0Var) {
        return d(u1Var, a(g0Var));
    }

    @NotNull
    public static final u1 c(@NotNull u1 u1Var, @NotNull g0 g0Var, @NotNull Function1<? super g0, ? extends g0> function1) {
        g0 a10 = a(g0Var);
        return d(u1Var, a10 != null ? (g0) function1.invoke(a10) : null);
    }

    @NotNull
    public static final u1 d(@NotNull u1 u1Var, g0 g0Var) {
        if (u1Var instanceof s1) {
            return d(((s1) u1Var).getOrigin(), g0Var);
        }
        if (g0Var == null || Intrinsics.a(g0Var, u1Var)) {
            return u1Var;
        }
        if (u1Var instanceof o0) {
            return new r0((o0) u1Var, g0Var);
        }
        if (u1Var instanceof a0) {
            return new c0((a0) u1Var, g0Var);
        }
        throw new r();
    }
}
