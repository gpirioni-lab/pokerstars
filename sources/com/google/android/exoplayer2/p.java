package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class p implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSource.Factory f16820a;

    public /* synthetic */ p(MediaSource.Factory factory) {
        this.f16820a = factory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$7(this.f16820a);
    }
}
