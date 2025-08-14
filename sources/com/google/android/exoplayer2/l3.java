package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class l3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16751a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16752b;

    public /* synthetic */ l3(SimpleBasePlayer.State state, boolean z10) {
        this.f16751a = state;
        this.f16752b = z10;
    }

    public final Object get() {
        return this.f16751a.buildUpon().setShuffleModeEnabled(this.f16752b).build();
    }
}
