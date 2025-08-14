package com.google.android.exoplayer2.upstream.experimental;

import android.os.Handler;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

@Deprecated
public class CombinedParallelSampleBandwidthEstimator implements BandwidthEstimator {
    private long bandwidthEstimate;
    private final BandwidthStatistic bandwidthStatistic;
    private final Clock clock;
    private final BandwidthMeter.EventListener.EventDispatcher eventDispatcher;
    private long lastReportedBandwidthEstimate;
    private final long minBytesTransferred;
    private final int minSamples;
    private long sampleBytesTransferred;
    private long sampleStartTimeMs;
    private int streamCount;
    private long totalBytesTransferred;
    private int totalSamplesAdded;

    public static class Builder {
        /* access modifiers changed from: private */
        public BandwidthStatistic bandwidthStatistic = new SlidingWeightedAverageBandwidthStatistic();
        /* access modifiers changed from: private */
        public Clock clock = Clock.DEFAULT;
        /* access modifiers changed from: private */
        public long minBytesTransferred;
        /* access modifiers changed from: private */
        public int minSamples;

        public CombinedParallelSampleBandwidthEstimator build() {
            return new CombinedParallelSampleBandwidthEstimator(this);
        }

        @CanIgnoreReturnValue
        public Builder setBandwidthStatistic(BandwidthStatistic bandwidthStatistic2) {
            Assertions.checkNotNull(bandwidthStatistic2);
            this.bandwidthStatistic = bandwidthStatistic2;
            return this;
        }

        /* access modifiers changed from: package-private */
        @VisibleForTesting
        @CanIgnoreReturnValue
        public Builder setClock(Clock clock2) {
            this.clock = clock2;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMinBytesTransferred(long j10) {
            boolean z10;
            if (j10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Assertions.checkArgument(z10);
            this.minBytesTransferred = j10;
            return this;
        }

        @CanIgnoreReturnValue
        public Builder setMinSamples(int i10) {
            boolean z10;
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            Assertions.checkArgument(z10);
            this.minSamples = i10;
            return this;
        }
    }

    private void maybeNotifyBandwidthSample(int i10, long j10, long j11) {
        if (j11 == Long.MIN_VALUE) {
            return;
        }
        if (i10 != 0 || j10 != 0 || j11 != this.lastReportedBandwidthEstimate) {
            this.lastReportedBandwidthEstimate = j11;
            this.eventDispatcher.bandwidthSample(i10, j10, j11);
        }
    }

    public void addEventListener(Handler handler, BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.addListener(handler, eventListener);
    }

    public long getBandwidthEstimate() {
        return this.bandwidthEstimate;
    }

    public void onBytesTransferred(DataSource dataSource, int i10) {
        long j10 = (long) i10;
        this.sampleBytesTransferred += j10;
        this.totalBytesTransferred += j10;
    }

    public void onNetworkTypeChange(long j10) {
        int i10;
        long elapsedRealtime = this.clock.elapsedRealtime();
        if (this.streamCount > 0) {
            i10 = (int) (elapsedRealtime - this.sampleStartTimeMs);
        } else {
            i10 = 0;
        }
        maybeNotifyBandwidthSample(i10, this.sampleBytesTransferred, j10);
        this.bandwidthStatistic.reset();
        this.bandwidthEstimate = Long.MIN_VALUE;
        this.sampleStartTimeMs = elapsedRealtime;
        this.sampleBytesTransferred = 0;
        this.totalSamplesAdded = 0;
        this.totalBytesTransferred = 0;
    }

    public void onTransferEnd(DataSource dataSource) {
        boolean z10;
        if (this.streamCount > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Assertions.checkState(z10);
        int i10 = this.streamCount - 1;
        this.streamCount = i10;
        if (i10 <= 0) {
            long elapsedRealtime = (long) ((int) (this.clock.elapsedRealtime() - this.sampleStartTimeMs));
            if (elapsedRealtime > 0) {
                this.bandwidthStatistic.addSample(this.sampleBytesTransferred, 1000 * elapsedRealtime);
                int i11 = this.totalSamplesAdded + 1;
                this.totalSamplesAdded = i11;
                if (i11 > this.minSamples && this.totalBytesTransferred > this.minBytesTransferred) {
                    this.bandwidthEstimate = this.bandwidthStatistic.getBandwidthEstimate();
                }
                maybeNotifyBandwidthSample((int) elapsedRealtime, this.sampleBytesTransferred, this.bandwidthEstimate);
                this.sampleBytesTransferred = 0;
            }
        }
    }

    public void onTransferInitializing(DataSource dataSource) {
    }

    public void onTransferStart(DataSource dataSource) {
        if (this.streamCount == 0) {
            this.sampleStartTimeMs = this.clock.elapsedRealtime();
        }
        this.streamCount++;
    }

    public void removeEventListener(BandwidthMeter.EventListener eventListener) {
        this.eventDispatcher.removeListener(eventListener);
    }

    private CombinedParallelSampleBandwidthEstimator(Builder builder) {
        this.bandwidthStatistic = builder.bandwidthStatistic;
        this.minSamples = builder.minSamples;
        this.minBytesTransferred = builder.minBytesTransferred;
        this.clock = builder.clock;
        this.eventDispatcher = new BandwidthMeter.EventListener.EventDispatcher();
        this.bandwidthEstimate = Long.MIN_VALUE;
        this.lastReportedBandwidthEstimate = Long.MIN_VALUE;
    }
}
