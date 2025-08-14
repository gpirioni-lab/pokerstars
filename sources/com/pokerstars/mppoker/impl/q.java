package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.FrameLayout;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class q implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32148a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32149b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f32150c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f32151d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f32152e;

    public /* synthetic */ q(GameViewHolder gameViewHolder, boolean z10, boolean z11, long j10, String str) {
        this.f32148a = gameViewHolder;
        this.f32149b = z10;
        this.f32150c = z11;
        this.f32151d = j10;
        this.f32152e = str;
    }

    public final void run(View view) {
        this.f32148a.lambda$showTournDealView$19(this.f32149b, this.f32150c, this.f32151d, this.f32152e, (FrameLayout) view);
    }
}
