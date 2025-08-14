package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.TextView;
import com.pokerstars.mppoker.impl.GameViewHolder;

public final /* synthetic */ class e0 implements GameViewHolder.VoidViewRunnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f32118a;

    public /* synthetic */ e0(String str) {
        this.f32118a = str;
    }

    public final void run(View view) {
        ((TextView) view).setText(this.f32118a);
    }
}
