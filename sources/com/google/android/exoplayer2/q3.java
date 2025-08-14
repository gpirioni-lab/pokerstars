package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class q3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16838a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16839b;

    public /* synthetic */ q3(SimpleBasePlayer.State state, boolean z10) {
        this.f16838a = state;
        this.f16839b = z10;
    }

    public final Object get() {
        return this.f16838a.buildUpon().setPlayWhenReady(this.f16839b, 1).build();
    }
}
