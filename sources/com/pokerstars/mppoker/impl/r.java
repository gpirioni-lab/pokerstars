package com.pokerstars.mppoker.impl;

import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class r implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32153a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32154b;

    public /* synthetic */ r(GameViewHolder gameViewHolder, boolean z10) {
        this.f32153a = gameViewHolder;
        this.f32154b = z10;
    }

    public final void run(View view) {
        this.f32153a.lambda$sideGameShow$23(this.f32154b, (ViewGroup) view);
    }
}
