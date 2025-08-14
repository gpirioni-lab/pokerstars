package hl;

import org.jetbrains.annotations.NotNull;

class l {
    public static final void a(boolean z10, @NotNull Number number) {
        if (!z10) {
            throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
        }
    }

    @NotNull
    public static e<Double> b(double d10, double d11) {
        return new d(d10, d11);
    }
}
