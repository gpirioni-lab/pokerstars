package com.google.android.exoplayer2.upstream.experimental;

@Deprecated
public interface BandwidthStatistic {
    void addSample(long j10, long j11);

    long getBandwidthEstimate();

    void reset();
}
