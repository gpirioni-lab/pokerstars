package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.common.base.Supplier;

public final /* synthetic */ class a0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BandwidthMeter f16432a;

    public /* synthetic */ a0(BandwidthMeter bandwidthMeter) {
        this.f16432a = bandwidthMeter;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$setBandwidthMeter$20(this.f16432a);
    }
}
