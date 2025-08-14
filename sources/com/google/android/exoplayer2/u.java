package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class u implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f16978a;

    public /* synthetic */ u(MediaSource.Factory factory) {
        this.f16978a = factory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$9(this.f16978a);
    }
}
