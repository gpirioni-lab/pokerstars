package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class u3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16984a;

    public /* synthetic */ u3(SimpleBasePlayer.State state) {
        this.f16984a = state;
    }

    public final Object get() {
        return this.f16984a.buildUpon().setDeviceVolume(this.f16984a.deviceVolume + 1).build();
    }
}
