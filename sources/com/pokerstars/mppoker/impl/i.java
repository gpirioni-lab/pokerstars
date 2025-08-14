package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class i implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f32131a;

    public /* synthetic */ i(boolean z10) {
        this.f32131a = z10;
    }

    public final void run(View view) {
        GameViewHolder.lambda$setHandVisibilityMode$32(this.f32131a, view);
    }
}
