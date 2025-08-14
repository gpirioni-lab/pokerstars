package kotlin.random;

import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

public final class d {
    @NotNull
    public static final String a(@NotNull Object obj, @NotNull Object obj2) {
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }

    public static final void b(int i10, int i11) {
        if (!(i11 > i10)) {
            throw new IllegalArgumentException(a(Integer.valueOf(i10), Integer.valueOf(i11)).toString());
        }
    }

    public static final void c(long j10, long j11) {
        if (!(j11 > j10)) {
            throw new IllegalArgumentException(a(Long.valueOf(j10), Long.valueOf(j11)).toString());
        }
    }

    public static final int d(int i10) {
        return 31 - Integer.numberOfLeadingZeros(i10);
    }

    public static final int e(@NotNull c cVar, @NotNull IntRange intRange) {
        if (intRange.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + intRange);
        } else if (intRange.e() < Integer.MAX_VALUE) {
            return cVar.e(intRange.d(), intRange.e() + 1);
        } else {
            if (intRange.d() > Integer.MIN_VALUE) {
                return cVar.e(intRange.d() - 1, intRange.e()) + 1;
            }
            return cVar.c();
        }
    }

    public static final int f(int i10, int i11) {
        return (i10 >>> (32 - i11)) & ((-i11) >> 31);
    }
}
