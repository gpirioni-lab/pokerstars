package com.pokerstars.mppoker.impl;

import android.view.View;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class e implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32113a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f32114b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f32115c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f32116d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f32117e;

    public /* synthetic */ e(GameViewHolder gameViewHolder, boolean z10, String str, String str2, long j10) {
        this.f32113a = gameViewHolder;
        this.f32114b = z10;
        this.f32115c = str;
        this.f32116d = str2;
        this.f32117e = j10;
    }

    public final void run(View view) {
        this.f32113a.lambda$askForStacks$27(this.f32114b, this.f32115c, this.f32116d, this.f32117e, (AddStacksView) view);
    }
}
