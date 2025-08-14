package xl;

import bm.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pl.a;
import pl.e;
import pl.u0;
import pm.f;

public final class n implements f {
    @NotNull
    public f.a a() {
        return f.a.BOTH;
    }

    @NotNull
    public f.b b(@NotNull a aVar, @NotNull a aVar2, e eVar) {
        if (!(aVar2 instanceof u0) || !(aVar instanceof u0)) {
            return f.b.UNKNOWN;
        }
        u0 u0Var = (u0) aVar2;
        u0 u0Var2 = (u0) aVar;
        if (!Intrinsics.a(u0Var.getName(), u0Var2.getName())) {
            return f.b.UNKNOWN;
        }
        if (c.a(u0Var) && c.a(u0Var2)) {
            return f.b.OVERRIDABLE;
        }
        if (c.a(u0Var) || c.a(u0Var2)) {
            return f.b.INCOMPATIBLE;
        }
        return f.b.UNKNOWN;
    }
}
