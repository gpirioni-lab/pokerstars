package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class g5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16700a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackParameters f16701b;

    public /* synthetic */ g5(SimpleBasePlayer.State state, PlaybackParameters playbackParameters) {
        this.f16700a = state;
        this.f16701b = playbackParameters;
    }

    public final Object get() {
        return this.f16700a.buildUpon().setPlaybackParameters(this.f16701b).build();
    }
}
