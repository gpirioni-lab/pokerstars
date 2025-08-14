package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.math.LongMath;
import com.google.common.util.concurrent.RateLimiter;
import java.util.concurrent.TimeUnit;

@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class SmoothRateLimiter extends RateLimiter {
    double maxPermits;
    private long nextFreeTicketMicros;
    double stableIntervalMicros;
    double storedPermits;

    static final class SmoothBursty extends SmoothRateLimiter {
        final double maxBurstSeconds;

        SmoothBursty(RateLimiter.SleepingStopwatch sleepingStopwatch, double d10) {
            super(sleepingStopwatch);
            this.maxBurstSeconds = d10;
        }

        /* access modifiers changed from: package-private */
        public double coolDownIntervalMicros() {
            return this.stableIntervalMicros;
        }

        /* access modifiers changed from: package-private */
        public void doSetRate(double d10, double d11) {
            double d12 = this.maxPermits;
            double d13 = this.maxBurstSeconds * d10;
            this.maxPermits = d13;
            if (d12 == Double.POSITIVE_INFINITY) {
                this.storedPermits = d13;
                return;
            }
            double d14 = 0.0d;
            if (d12 != 0.0d) {
                d14 = (this.storedPermits * d13) / d12;
            }
            this.storedPermits = d14;
        }

        /* access modifiers changed from: package-private */
        public long storedPermitsToWaitTime(double d10, double d11) {
            return 0;
        }
    }

    static final class SmoothWarmingUp extends SmoothRateLimiter {
        private double coldFactor;
        private double slope;
        private double thresholdPermits;
        private final long warmupPeriodMicros;

        SmoothWarmingUp(RateLimiter.SleepingStopwatch sleepingStopwatch, long j10, TimeUnit timeUnit, double d10) {
            super(sleepingStopwatch);
            this.warmupPeriodMicros = timeUnit.toMicros(j10);
            this.coldFactor = d10;
        }

        private double permitsToTime(double d10) {
            return this.stableIntervalMicros + (d10 * this.slope);
        }

        /* access modifiers changed from: package-private */
        public double coolDownIntervalMicros() {
            return ((double) this.warmupPeriodMicros) / this.maxPermits;
        }

        /* access modifiers changed from: package-private */
        public void doSetRate(double d10, double d11) {
            double d12 = this.maxPermits;
            double d13 = this.coldFactor * d11;
            long j10 = this.warmupPeriodMicros;
            double d14 = (((double) j10) * 0.5d) / d11;
            this.thresholdPermits = d14;
            double d15 = ((((double) j10) * 2.0d) / (d11 + d13)) + d14;
            this.maxPermits = d15;
            this.slope = (d13 - d11) / (d15 - d14);
            if (d12 == Double.POSITIVE_INFINITY) {
                this.storedPermits = 0.0d;
                return;
            }
            if (d12 != 0.0d) {
                d15 = (this.storedPermits * d15) / d12;
            }
            this.storedPermits = d15;
        }

        /* access modifiers changed from: package-private */
        public long storedPermitsToWaitTime(double d10, double d11) {
            long j10;
            double d12 = d10 - this.thresholdPermits;
            if (d12 > 0.0d) {
                double min = Math.min(d12, d11);
                j10 = (long) (((permitsToTime(d12) + permitsToTime(d12 - min)) * min) / 2.0d);
                d11 -= min;
            } else {
                j10 = 0;
            }
            return j10 + ((long) (this.stableIntervalMicros * d11));
        }
    }

    /* access modifiers changed from: package-private */
    public abstract double coolDownIntervalMicros();

    /* access modifiers changed from: package-private */
    public final double doGetRate() {
        return ((double) TimeUnit.SECONDS.toMicros(1)) / this.stableIntervalMicros;
    }

    /* access modifiers changed from: package-private */
    public abstract void doSetRate(double d10, double d11);

    /* access modifiers changed from: package-private */
    public final void doSetRate(double d10, long j10) {
        resync(j10);
        double micros = ((double) TimeUnit.SECONDS.toMicros(1)) / d10;
        this.stableIntervalMicros = micros;
        doSetRate(d10, micros);
    }

    /* access modifiers changed from: package-private */
    public final long queryEarliestAvailable(long j10) {
        return this.nextFreeTicketMicros;
    }

    /* access modifiers changed from: package-private */
    public final long reserveEarliestAvailable(int i10, long j10) {
        resync(j10);
        long j11 = this.nextFreeTicketMicros;
        double d10 = (double) i10;
        double min = Math.min(d10, this.storedPermits);
        this.nextFreeTicketMicros = LongMath.saturatedAdd(this.nextFreeTicketMicros, storedPermitsToWaitTime(this.storedPermits, min) + ((long) ((d10 - min) * this.stableIntervalMicros)));
        this.storedPermits -= min;
        return j11;
    }

    /* access modifiers changed from: package-private */
    public void resync(long j10) {
        long j11 = this.nextFreeTicketMicros;
        if (j10 > j11) {
            this.storedPermits = Math.min(this.maxPermits, this.storedPermits + (((double) (j10 - j11)) / coolDownIntervalMicros()));
            this.nextFreeTicketMicros = j10;
        }
    }

    /* access modifiers changed from: package-private */
    public abstract long storedPermitsToWaitTime(double d10, double d11);

    private SmoothRateLimiter(RateLimiter.SleepingStopwatch sleepingStopwatch) {
        super(sleepingStopwatch);
        this.nextFreeTicketMicros = 0;
    }
}
