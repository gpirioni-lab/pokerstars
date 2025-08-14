package hl;

import java.util.NoSuchElementException;
import kotlin.random.c;
import kotlin.random.d;
import kotlin.ranges.IntRange;
import kotlin.ranges.a;
import org.jetbrains.annotations.NotNull;

class m extends l {
    public static float c(float f10, float f11) {
        return f10 < f11 ? f11 : f10;
    }

    public static int d(int i10, int i11) {
        return i10 < i11 ? i11 : i10;
    }

    public static long e(long j10, long j11) {
        return j10 < j11 ? j11 : j10;
    }

    public static double f(double d10, double d11) {
        return d10 > d11 ? d11 : d10;
    }

    public static int g(int i10, int i11) {
        return i10 > i11 ? i11 : i10;
    }

    public static long h(long j10, long j11) {
        return j10 > j11 ? j11 : j10;
    }

    public static float i(float f10, float f11, float f12) {
        if (f11 <= f12) {
            return f10 < f11 ? f11 : f10 > f12 ? f12 : f10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f12 + " is less than minimum " + f11 + '.');
    }

    public static int j(int i10, int i11, int i12) {
        if (i11 <= i12) {
            return i10 < i11 ? i11 : i10 > i12 ? i12 : i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    public static int k(int i10, @NotNull f<Integer> fVar) {
        if (fVar instanceof e) {
            return ((Number) m(Integer.valueOf(i10), (e) fVar)).intValue();
        }
        if (fVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + fVar + '.');
        } else if (i10 < fVar.getStart().intValue()) {
            return fVar.getStart().intValue();
        } else {
            if (i10 > fVar.c().intValue()) {
                return fVar.c().intValue();
            }
            return i10;
        }
    }

    public static long l(long j10, long j11, long j12) {
        if (j11 <= j12) {
            return j10 < j11 ? j11 : j10 > j12 ? j12 : j10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + j12 + " is less than minimum " + j11 + '.');
    }

    @NotNull
    public static final <T extends Comparable<? super T>> T m(@NotNull T t10, @NotNull e<T> eVar) {
        if (eVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot coerce value to an empty range: " + eVar + '.');
        } else if (eVar.b(t10, eVar.getStart()) && !eVar.b(eVar.getStart(), t10)) {
            return eVar.getStart();
        } else {
            if (!eVar.b(eVar.c(), t10) || eVar.b(t10, eVar.c())) {
                return t10;
            }
            return eVar.c();
        }
    }

    @NotNull
    public static h n(long j10, int i10) {
        return h.f38723d.a(j10, (long) i10, -1);
    }

    @NotNull
    public static a o(int i10, int i11) {
        return a.f39172d.a(i10, i11, -1);
    }

    public static int p(@NotNull IntRange intRange, @NotNull c cVar) {
        try {
            return d.e(cVar, intRange);
        } catch (IllegalArgumentException e10) {
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @NotNull
    public static a q(@NotNull a aVar, int i10) {
        boolean z10;
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        l.a(z10, Integer.valueOf(i10));
        a.C0684a aVar2 = a.f39172d;
        int d10 = aVar.d();
        int e10 = aVar.e();
        if (aVar.f() <= 0) {
            i10 = -i10;
        }
        return aVar2.a(d10, e10, i10);
    }

    @NotNull
    public static IntRange r(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            return IntRange.f39170e.a();
        }
        return new IntRange(i10, i11 - 1);
    }
}
