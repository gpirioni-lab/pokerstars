package com.pokerstars.mppoker.impl;

import android.view.View;
import android.view.ViewGroup;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class n implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32140a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f32141b;

    public /* synthetic */ n(GameViewHolder gameViewHolder, String str) {
        this.f32140a = gameViewHolder;
        this.f32141b = str;
    }

    public final void run(View view) {
        this.f32140a.lambda$sideGameExecuteJS$22(this.f32141b, (ViewGroup) view);
    }
}
