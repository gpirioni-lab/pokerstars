package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.error.h;
import org.jetbrains.annotations.NotNull;

public final class i0 {
    public static final boolean a(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        if ((N0 instanceof h) || ((N0 instanceof a0) && (((a0) N0).R0() instanceof h))) {
            return true;
        }
        return false;
    }

    public static final boolean b(@NotNull g0 g0Var) {
        return r1.l(g0Var);
    }
}
