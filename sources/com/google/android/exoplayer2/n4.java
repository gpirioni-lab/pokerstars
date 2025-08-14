package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.Size;
import com.google.common.base.Supplier;

public final /* synthetic */ class n4 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16788a;

    public /* synthetic */ n4(SimpleBasePlayer.State state) {
        this.f16788a = state;
    }

    public final Object get() {
        return this.f16788a.buildUpon().setSurfaceSize(Size.ZERO).build();
    }
}
