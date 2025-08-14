package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class f implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32119a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32120b;

    public /* synthetic */ f(GameViewHolder gameViewHolder, boolean z10) {
        this.f32119a = gameViewHolder;
        this.f32120b = z10;
    }

    public final void run(View view) {
        this.f32119a.lambda$showChatView$8(this.f32120b, view);
    }
}
