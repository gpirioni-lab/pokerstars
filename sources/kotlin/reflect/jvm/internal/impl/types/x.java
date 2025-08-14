package kotlin.reflect.jvm.internal.impl.types;

import org.jetbrains.annotations.NotNull;
import pl.f1;

public class x {
    public static /* synthetic */ j1 b(x xVar, f1 f1Var, y yVar, i1 i1Var, g0 g0Var, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 8) != 0) {
                g0Var = i1Var.c(f1Var, yVar);
            }
            return xVar.a(f1Var, yVar, i1Var, g0Var);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeProjection");
    }

    @NotNull
    public j1 a(@NotNull f1 f1Var, @NotNull y yVar, @NotNull i1 i1Var, @NotNull g0 g0Var) {
        return new l1(v1.OUT_VARIANCE, g0Var);
    }
}
