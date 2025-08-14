package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class t implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f16954a;

    public /* synthetic */ t(RenderersFactory renderersFactory) {
        this.f16954a = renderersFactory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$8(this.f16954a);
    }
}
