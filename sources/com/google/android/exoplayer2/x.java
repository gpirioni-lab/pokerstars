package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class x implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LoadControl f17098a;

    public /* synthetic */ x(LoadControl loadControl) {
        this.f17098a = loadControl;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$11(this.f17098a);
    }
}
