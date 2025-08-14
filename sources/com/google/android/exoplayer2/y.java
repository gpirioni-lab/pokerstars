package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.common.base.Supplier;

public final /* synthetic */ class y implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BandwidthMeter f17102a;

    public /* synthetic */ y(BandwidthMeter bandwidthMeter) {
        this.f17102a = bandwidthMeter;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$12(this.f17102a);
    }
}
