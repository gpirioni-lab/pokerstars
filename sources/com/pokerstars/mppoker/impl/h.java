package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class h implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f32129a;

    public /* synthetic */ h(boolean z10) {
        this.f32129a = z10;
    }

    public final void run(View view) {
        GameViewHolder.lambda$setHandVisibilityMode$31(this.f32129a, view);
    }
}
