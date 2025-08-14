package org.joda.time;

public abstract class h implements Comparable<h> {
    public abstract long a(long j10, int i10);

    public abstract long c(long j10, long j11);

    public abstract int d(long j10, long j11);

    public abstract long g(long j10, long j11);

    public abstract i l();

    public abstract long m();

    public abstract boolean n();

    public abstract boolean o();

    public long p(long j10, int i10) {
        if (i10 == Integer.MIN_VALUE) {
            return q(j10, (long) i10);
        }
        return a(j10, -i10);
    }

    public long q(long j10, long j11) {
        if (j11 != Long.MIN_VALUE) {
            return c(j10, -j11);
        }
        throw new ArithmeticException("Long.MIN_VALUE cannot be negated");
    }
}
