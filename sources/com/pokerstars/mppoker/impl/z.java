package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.TextView;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class z implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32173a;

    public /* synthetic */ z(GameViewHolder gameViewHolder) {
        this.f32173a = gameViewHolder;
    }

    public final void run(View view) {
        this.f32173a.lambda$showHandHistory$5((TextView) view);
    }
}
