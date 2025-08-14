package com.google.android.exoplayer2;

import android.content.Context;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class s implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16852a;

    public /* synthetic */ s(Context context) {
        this.f16852a = context;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$3(this.f16852a);
    }
}
