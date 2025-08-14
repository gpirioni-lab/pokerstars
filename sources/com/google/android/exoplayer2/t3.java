package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class t3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16961b;

    public /* synthetic */ t3(SimpleBasePlayer.State state, boolean z10) {
        this.f16960a = state;
        this.f16961b = z10;
    }

    public final Object get() {
        return this.f16960a.buildUpon().setIsDeviceMuted(this.f16961b).build();
    }
}
