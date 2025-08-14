package com.google.android.exoplayer2;

import android.content.Context;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class m implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16755a;

    public /* synthetic */ m(Context context) {
        this.f16755a = context;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$4(this.f16755a);
    }
}
