package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class p5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16830a;

    public /* synthetic */ p5(SimpleBasePlayer.State state) {
        this.f16830a = state;
    }

    public final Object get() {
        return this.f16830a.buildUpon().setPlaybackState(1).setTotalBufferedDurationMs(SimpleBasePlayer.PositionSupplier.ZERO).setContentBufferedPositionMs(t5.a(SimpleBasePlayer.getContentPositionMsInternal(this.f16830a))).setAdBufferedPositionMs(this.f16830a.adPositionMsSupplier).setIsLoading(false).build();
    }
}
