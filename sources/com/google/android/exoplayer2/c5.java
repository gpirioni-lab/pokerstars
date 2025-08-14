package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class c5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16628a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16629b;

    public /* synthetic */ c5(SimpleBasePlayer.State state, int i10) {
        this.f16628a = state;
        this.f16629b = i10;
    }

    public final Object get() {
        return this.f16628a.buildUpon().setDeviceVolume(this.f16629b).build();
    }
}
