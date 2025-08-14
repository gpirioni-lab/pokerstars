package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class d implements GameViewHolder.ViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f32112a;

    public /* synthetic */ d(boolean z10) {
        this.f32112a = z10;
    }

    public final Object run(View view) {
        return GameViewHolder.lambda$closeAskForStacksView$28(this.f32112a, (AddStacksView) view);
    }
}
