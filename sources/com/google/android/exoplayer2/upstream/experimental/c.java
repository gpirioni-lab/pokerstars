package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import com.google.android.exoplayer2.util.Clock;
import java.util.Deque;

public final /* synthetic */ class c implements SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f17028a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Clock f17029b;

    public /* synthetic */ c(long j10, Clock clock) {
        this.f17028a = j10;
        this.f17029b = clock;
    }

    public final boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getAgeBasedEvictionFunction$1(this.f17028a, this.f17029b, deque);
    }
}
