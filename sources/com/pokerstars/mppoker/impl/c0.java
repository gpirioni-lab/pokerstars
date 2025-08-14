package com.pokerstars.mppoker.impl;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class c0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GameViewHolder f32111a;

    public /* synthetic */ c0(GameViewHolder gameViewHolder) {
        this.f32111a = gameViewHolder;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return this.f32111a.lambda$attach$15(textView, i10, keyEvent);
    }
}
