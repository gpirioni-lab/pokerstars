package com.google.android.exoplayer2;

import android.content.Context;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class k implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16736a;

    public /* synthetic */ k(Context context) {
        this.f16736a = context;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$1(this.f16736a);
    }
}
