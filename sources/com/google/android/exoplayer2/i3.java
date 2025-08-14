package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class i3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16716a;

    public /* synthetic */ i3(SimpleBasePlayer.State state) {
        this.f16716a = state;
    }

    public final Object get() {
        return this.f16716a.buildUpon().setDeviceVolume(Math.max(0, this.f16716a.deviceVolume - 1)).build();
    }
}
