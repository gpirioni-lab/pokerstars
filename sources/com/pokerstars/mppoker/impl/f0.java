package com.pokerstars.mppoker.impl;

import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class f0 implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32121a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32122b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32123c;

    public /* synthetic */ f0(GameViewHolder gameViewHolder, boolean z10, boolean z11) {
        this.f32121a = gameViewHolder;
        this.f32122b = z10;
        this.f32123c = z11;
    }

    public final void run(View view) {
        this.f32121a.lambda$showHandHistory$6(this.f32122b, this.f32123c, (ViewGroup) view);
    }
}
