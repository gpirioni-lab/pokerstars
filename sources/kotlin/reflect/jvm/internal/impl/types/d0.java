package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import sk.r;

public final class d0 {
    @NotNull
    public static final a0 a(@NotNull g0 g0Var) {
        return (a0) g0Var.N0();
    }

    public static final boolean b(@NotNull g0 g0Var) {
        return g0Var.N0() instanceof a0;
    }

    @NotNull
    public static final o0 c(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        if (N0 instanceof a0) {
            return ((a0) N0).S0();
        }
        if (N0 instanceof o0) {
            return (o0) N0;
        }
        throw new r();
    }

    @NotNull
    public static final o0 d(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        if (N0 instanceof a0) {
            return ((a0) N0).T0();
        }
        if (N0 instanceof o0) {
            return (o0) N0;
        }
        throw new r();
    }
}
