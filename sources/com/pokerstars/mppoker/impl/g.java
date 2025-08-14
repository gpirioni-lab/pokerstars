package com.pokerstars.mppoker.impl;

import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class g implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32124a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32125b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32126c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f32127d;

    public /* synthetic */ g(GameViewHolder gameViewHolder, String str, boolean z10, boolean z11) {
        this.f32124a = gameViewHolder;
        this.f32125b = str;
        this.f32126c = z10;
        this.f32127d = z11;
    }

    public final void run(View view) {
        this.f32124a.lambda$sideGameLoadUrl$21(this.f32125b, this.f32126c, this.f32127d, (ViewGroup) view);
    }
}
