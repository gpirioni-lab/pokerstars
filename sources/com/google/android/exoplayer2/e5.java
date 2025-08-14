package com.google.android.exoplayer2;

import android.view.SurfaceHolder;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class e5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16681a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SurfaceHolder f16682b;

    public /* synthetic */ e5(SimpleBasePlayer.State state, SurfaceHolder surfaceHolder) {
        this.f16681a = state;
        this.f16682b = surfaceHolder;
    }

    public final Object get() {
        return this.f16681a.buildUpon().setSurfaceSize(SimpleBasePlayer.getSurfaceHolderSize(this.f16682b)).build();
    }
}
