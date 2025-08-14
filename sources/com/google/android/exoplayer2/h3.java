package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class h3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16704a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16705b;

    public /* synthetic */ h3(SimpleBasePlayer.State state, boolean z10) {
        this.f16704a = state;
        this.f16705b = z10;
    }

    public final Object get() {
        return this.f16704a.buildUpon().setIsDeviceMuted(this.f16705b).build();
    }
}
