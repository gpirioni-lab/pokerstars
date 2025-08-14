package kn;

import org.jetbrains.annotations.NotNull;

class e {
    public static final double a(double d10, @NotNull d dVar, @NotNull d dVar2) {
        long convert = dVar2.getTimeUnit$kotlin_stdlib().convert(1, dVar.getTimeUnit$kotlin_stdlib());
        if (convert > 0) {
            return d10 * ((double) convert);
        }
        return d10 / ((double) dVar.getTimeUnit$kotlin_stdlib().convert(1, dVar2.getTimeUnit$kotlin_stdlib()));
    }

    public static final long b(long j10, @NotNull d dVar, @NotNull d dVar2) {
        return dVar2.getTimeUnit$kotlin_stdlib().convert(j10, dVar.getTimeUnit$kotlin_stdlib());
    }

    public static final long c(long j10, @NotNull d dVar, @NotNull d dVar2) {
        return dVar2.getTimeUnit$kotlin_stdlib().convert(j10, dVar.getTimeUnit$kotlin_stdlib());
    }
}
