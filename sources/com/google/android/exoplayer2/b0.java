package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class b0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f16620a;

    public /* synthetic */ b0(MediaSource.Factory factory) {
        this.f16620a = factory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$setMediaSourceFactory$17(this.f16620a);
    }
}
