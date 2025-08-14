package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class q implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f16831a;

    public /* synthetic */ q(RenderersFactory renderersFactory) {
        this.f16831a = renderersFactory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$2(this.f16831a);
    }
}
