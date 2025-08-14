package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.Size;
import com.google.common.base.Supplier;

public final /* synthetic */ class k3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16740a;

    public /* synthetic */ k3(SimpleBasePlayer.State state) {
        this.f16740a = state;
    }

    public final Object get() {
        return this.f16740a.buildUpon().setSurfaceSize(Size.UNKNOWN).build();
    }
}
