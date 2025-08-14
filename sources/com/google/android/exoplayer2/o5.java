package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class o5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16803a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f16804b;

    public /* synthetic */ o5(SimpleBasePlayer.State state, float f10) {
        this.f16803a = state;
        this.f16804b = f10;
    }

    public final Object get() {
        return this.f16803a.buildUpon().setVolume(this.f16804b).build();
    }
}
