package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class f5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16692a;

    public /* synthetic */ f5(SimpleBasePlayer.State state) {
        this.f16692a = state;
    }

    public final Object get() {
        return SimpleBasePlayer.lambda$prepare$7(this.f16692a);
    }
}
