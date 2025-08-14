package com.google.android.exoplayer2;

import android.view.SurfaceView;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class j3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16728a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceView f16729b;

    public /* synthetic */ j3(SimpleBasePlayer.State state, SurfaceView surfaceView) {
        this.f16728a = state;
        this.f16729b = surfaceView;
    }

    public final Object get() {
        return this.f16728a.buildUpon().setSurfaceSize(SimpleBasePlayer.getSurfaceHolderSize(this.f16729b.getHolder())).build();
    }
}
