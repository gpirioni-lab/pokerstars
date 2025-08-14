package rm;

import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class d extends o<Byte> {
    public d(byte b10) {
        super(Byte.valueOf(b10));
    }

    @NotNull
    /* renamed from: c */
    public o0 a(@NotNull h0 h0Var) {
        return h0Var.l().t();
    }

    @NotNull
    public String toString() {
        return ((Number) b()).intValue() + ".toByte()";
    }
}
