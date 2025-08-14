package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class n implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f16779a;

    public /* synthetic */ n(MediaSource.Factory factory) {
        this.f16779a = factory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$5(this.f16779a);
    }
}
