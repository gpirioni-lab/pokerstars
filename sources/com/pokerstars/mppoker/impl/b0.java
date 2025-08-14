package com.pokerstars.mppoker.impl;

import android.widget.TextView;

public final /* synthetic */ class b0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32106a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HorizontalMenuSelectorView f32107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f32108c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextView f32109d;

    public /* synthetic */ b0(GameViewHolder gameViewHolder, HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2) {
        this.f32106a = gameViewHolder;
        this.f32107b = horizontalMenuSelectorView;
        this.f32108c = textView;
        this.f32109d = textView2;
    }

    public final void run() {
        this.f32106a.lambda$showHandHistory$3(this.f32107b, this.f32108c, this.f32109d);
    }
}
