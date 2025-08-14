package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.TextView;

public final /* synthetic */ class y implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32169a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HorizontalMenuSelectorView f32170b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f32171c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextView f32172d;

    public /* synthetic */ y(GameViewHolder gameViewHolder, HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2) {
        this.f32169a = gameViewHolder;
        this.f32170b = horizontalMenuSelectorView;
        this.f32171c = textView;
        this.f32172d = textView2;
    }

    public final void onClick(View view) {
        this.f32169a.lambda$showHandHistory$1(this.f32170b, this.f32171c, this.f32172d, view);
    }
}
