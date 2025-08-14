package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.upstream.experimental.SlidingWeightedAverageBandwidthStatistic;
import java.util.Deque;

public final /* synthetic */ class b implements SlidingWeightedAverageBandwidthStatistic.SampleEvictionFunction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f17027a;

    public /* synthetic */ b(long j10) {
        this.f17027a = j10;
    }

    public final boolean shouldEvictSample(Deque deque) {
        return SlidingWeightedAverageBandwidthStatistic.lambda$getMaxCountEvictionFunction$0(this.f17027a, deque);
    }
}
