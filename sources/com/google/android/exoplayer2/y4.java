package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class y4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f17105a;

    public /* synthetic */ y4(SimpleBasePlayer.State state) {
        this.f17105a = state;
    }

    public final Object get() {
        return this.f17105a.buildUpon().setDeviceVolume(Math.max(0, this.f17105a.deviceVolume - 1)).build();
    }
}
