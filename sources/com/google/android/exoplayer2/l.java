package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class l implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f16744a;

    public /* synthetic */ l(RenderersFactory renderersFactory) {
        this.f16744a = renderersFactory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$setRenderersFactory$16(this.f16744a);
    }
}
