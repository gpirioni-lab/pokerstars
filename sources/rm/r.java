package rm;

import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class r extends o<Long> {
    public r(long j10) {
        super(Long.valueOf(j10));
    }

    @NotNull
    /* renamed from: c */
    public o0 a(@NotNull h0 h0Var) {
        return h0Var.l().F();
    }

    @NotNull
    public String toString() {
        return ((Number) b()).longValue() + ".toLong()";
    }
}
