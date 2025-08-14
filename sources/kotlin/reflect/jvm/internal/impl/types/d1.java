package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;

public final class d1 {
    public static final n a(@NotNull g0 g0Var) {
        n nVar;
        u1 N0 = g0Var.N0();
        if (N0 instanceof n) {
            nVar = (n) N0;
        } else {
            nVar = null;
        }
        if (nVar == null || !nVar.D0()) {
            return null;
        }
        return nVar;
    }

    public static final boolean b(@NotNull g0 g0Var) {
        u1 N0 = g0Var.N0();
        n nVar = N0 instanceof n ? (n) N0 : null;
        if (nVar != null) {
            return nVar.D0();
        }
        return false;
    }
}
