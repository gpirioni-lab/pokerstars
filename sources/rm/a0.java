package rm;

import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;
import pl.x;

public final class a0 extends b0<Short> {
    public a0(short s10) {
        super(Short.valueOf(s10));
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        o0 o0Var;
        e a10 = x.a(h0Var, k.a.A0);
        if (a10 != null) {
            o0Var = a10.n();
        } else {
            o0Var = null;
        }
        if (o0Var == null) {
            return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.NOT_FOUND_UNSIGNED_TYPE, "UShort");
        }
        return o0Var;
    }

    @NotNull
    public String toString() {
        return ((Number) b()).intValue() + ".toUShort()";
    }
}
