package rm;

import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;
import pl.x;

public final class y extends b0<Integer> {
    public y(int i10) {
        super(Integer.valueOf(i10));
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        o0 o0Var;
        e a10 = x.a(h0Var, k.a.B0);
        if (a10 != null) {
            o0Var = a10.n();
        } else {
            o0Var = null;
        }
        if (o0Var == null) {
            return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.NOT_FOUND_UNSIGNED_TYPE, "UInt");
        }
        return o0Var;
    }

    @NotNull
    public String toString() {
        return ((Number) b()).intValue() + ".toUInt()";
    }
}
