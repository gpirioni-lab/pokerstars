package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class o implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32142a;

    public /* synthetic */ o(GameViewHolder gameViewHolder) {
        this.f32142a = gameViewHolder;
    }

    public final void run(View view) {
        this.f32142a.lambda$showHandHistory$4((HorizontalMenuSelectorView) view);
    }
}
