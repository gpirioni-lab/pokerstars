package rm;

import kotlin.reflect.jvm.internal.impl.types.error.j;
import kotlin.reflect.jvm.internal.impl.types.g0;
import kotlin.reflect.jvm.internal.impl.types.o0;
import ml.k;
import org.jetbrains.annotations.NotNull;
import pl.e;
import pl.h0;

public final class x extends b0<Byte> {
    public x(byte b10) {
        super(Byte.valueOf(b10));
    }

    @NotNull
    public g0 a(@NotNull h0 h0Var) {
        o0 o0Var;
        e a10 = pl.x.a(h0Var, k.a.f43976z0);
        if (a10 != null) {
            o0Var = a10.n();
        } else {
            o0Var = null;
        }
        if (o0Var == null) {
            return kotlin.reflect.jvm.internal.impl.types.error.k.d(j.NOT_FOUND_UNSIGNED_TYPE, "UByte");
        }
        return o0Var;
    }

    @NotNull
    public String toString() {
        return ((Number) b()).intValue() + ".toUByte()";
    }
}
