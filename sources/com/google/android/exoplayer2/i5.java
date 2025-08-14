package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class i5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16718a;

    public /* synthetic */ i5(SimpleBasePlayer.State state) {
        this.f16718a = state;
    }

    public final Object get() {
        return this.f16718a.buildUpon().setDeviceVolume(this.f16718a.deviceVolume + 1).build();
    }
}
