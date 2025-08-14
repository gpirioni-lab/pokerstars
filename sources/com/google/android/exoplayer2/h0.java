package com.google.android.exoplayer2;

import android.content.Context;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class h0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16702a;

    public /* synthetic */ h0(Context context) {
        this.f16702a = context;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$0(this.f16702a);
    }
}
