package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class o implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RenderersFactory f16790a;

    public /* synthetic */ o(RenderersFactory renderersFactory) {
        this.f16790a = renderersFactory;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$6(this.f16790a);
    }
}
