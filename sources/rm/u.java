package rm;

import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class u extends o<Short> {
    public u(short s10) {
        super(Short.valueOf(s10));
    }

    @NotNull
    /* renamed from: c */
    public o0 a(@NotNull h0 h0Var) {
        return h0Var.l().T();
    }

    @NotNull
    public String toString() {
        return ((Number) b()).intValue() + ".toShort()";
    }
}
