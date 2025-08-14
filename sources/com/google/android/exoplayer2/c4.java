package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class c4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16626a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16627b;

    public /* synthetic */ c4(SimpleBasePlayer.State state, int i10) {
        this.f16626a = state;
        this.f16627b = i10;
    }

    public final Object get() {
        return this.f16626a.buildUpon().setDeviceVolume(this.f16627b).build();
    }
}
