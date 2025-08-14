package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class l0 {
    public static final int a(int i10, int i11) {
        return Intrinsics.b(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j10, long j11) {
        return Intrinsics.c(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    public static final long c(long j10, long j11) {
        if (j11 < 0) {
            if (Long.compare(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE) < 0) {
                return j10;
            }
            return e0.c(j10 - j11);
        } else if (j10 >= 0) {
            return e0.c(j10 % j11);
        } else {
            long j12 = j10 - ((((j10 >>> 1) / j11) << 1) * j11);
            if (Long.compare(e0.c(j12) ^ Long.MIN_VALUE, e0.c(j11) ^ Long.MIN_VALUE) < 0) {
                j11 = 0;
            }
            return e0.c(j12 - j11);
        }
    }

    @NotNull
    public static final String d(long j10) {
        return e(j10, 10);
    }

    @NotNull
    public static final String e(long j10, int i10) {
        if (j10 >= 0) {
            return Long.toString(j10, CharsKt__CharJVMKt.checkRadix(i10));
        }
        long j11 = (long) i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        return Long.toString(j12, CharsKt__CharJVMKt.checkRadix(i10)) + Long.toString(j13, CharsKt__CharJVMKt.checkRadix(i10));
    }
}
