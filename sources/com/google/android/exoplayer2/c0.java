package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class c0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoadControl f16624a;

    public /* synthetic */ c0(LoadControl loadControl) {
        this.f16624a = loadControl;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$setLoadControl$19(this.f16624a);
    }
}
