package com.pokerstars.mppoker.impl;

import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class p implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32143a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32144b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32145c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f32146d;

    public /* synthetic */ p(GameViewHolder gameViewHolder, boolean z10, boolean z11, String str) {
        this.f32143a = gameViewHolder;
        this.f32144b = z10;
        this.f32145c = z11;
        this.f32146d = str;
    }

    public final void run(View view) {
        this.f32143a.lambda$setupSideGameView$20(this.f32144b, this.f32145c, this.f32146d, (ViewGroup) view);
    }
}
