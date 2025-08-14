package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.common.base.Supplier;

public final /* synthetic */ class r3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrackSelectionParameters f16847b;

    public /* synthetic */ r3(SimpleBasePlayer.State state, TrackSelectionParameters trackSelectionParameters) {
        this.f16846a = state;
        this.f16847b = trackSelectionParameters;
    }

    public final Object get() {
        return this.f16846a.buildUpon().setTrackSelectionParameters(this.f16847b).build();
    }
}
