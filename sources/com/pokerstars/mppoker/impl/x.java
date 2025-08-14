package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.TextView;

public final /* synthetic */ class x implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32162a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HorizontalMenuSelectorView f32163b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TextView f32164c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TextView f32165d;

    public /* synthetic */ x(GameViewHolder gameViewHolder, HorizontalMenuSelectorView horizontalMenuSelectorView, TextView textView, TextView textView2) {
        this.f32162a = gameViewHolder;
        this.f32163b = horizontalMenuSelectorView;
        this.f32164c = textView;
        this.f32165d = textView2;
    }

    public final void onClick(View view) {
        this.f32162a.lambda$showHandHistory$0(this.f32163b, this.f32164c, this.f32165d, view);
    }
}
