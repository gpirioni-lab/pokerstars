package ln;

import org.jetbrains.annotations.NotNull;
import sk.t;

public final class z {
    @NotNull
    public static final <T> x<T> a(y1 y1Var) {
        return new y(y1Var);
    }

    public static /* synthetic */ x b(y1 y1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            y1Var = null;
        }
        return a(y1Var);
    }

    public static final <T> boolean c(@NotNull x<T> xVar, @NotNull Object obj) {
        Throwable e10 = t.e(obj);
        return e10 == null ? xVar.c0(obj) : xVar.b0(e10);
    }
}
