package rm;

import kotlin.reflect.jvm.internal.impl.types.o0;
import org.jetbrains.annotations.NotNull;
import pl.h0;

public final class i extends g<Double> {
    public i(double d10) {
        super(Double.valueOf(d10));
    }

    @NotNull
    /* renamed from: c */
    public o0 a(@NotNull h0 h0Var) {
        return h0Var.l().z();
    }

    @NotNull
    public String toString() {
        return ((Number) b()).doubleValue() + ".toDouble()";
    }
}
