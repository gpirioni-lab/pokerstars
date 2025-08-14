package com.google.android.exoplayer2.upstream.experimental;

@Deprecated
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {
    public static final double DEFAULT_SMOOTHING_FACTOR = 0.9999d;
    private long bitrateEstimate;
    private final double smoothingFactor;

    public ExponentialWeightedAverageStatistic() {
        this(0.9999d);
    }

    public void addSample(long j10, long j11) {
        long j12 = (8000000 * j10) / j11;
        if (this.bitrateEstimate == Long.MIN_VALUE) {
            this.bitrateEstimate = j12;
            return;
        }
        double pow = Math.pow(this.smoothingFactor, Math.sqrt((double) j10));
        this.bitrateEstimate = (long) ((((double) this.bitrateEstimate) * pow) + ((1.0d - pow) * ((double) j12)));
    }

    public long getBandwidthEstimate() {
        return this.bitrateEstimate;
    }

    public void reset() {
        this.bitrateEstimate = Long.MIN_VALUE;
    }

    public ExponentialWeightedAverageStatistic(double d10) {
        this.smoothingFactor = d10;
        this.bitrateEstimate = Long.MIN_VALUE;
    }
}
