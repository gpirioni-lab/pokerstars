package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class p3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16827a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16828b;

    public /* synthetic */ p3(SimpleBasePlayer.State state, int i10) {
        this.f16827a = state;
        this.f16828b = i10;
    }

    public final Object get() {
        return this.f16827a.buildUpon().setRepeatMode(this.f16828b).build();
    }
}
