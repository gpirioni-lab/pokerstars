package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.SeekBar;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SeekBar f32110a;

    public /* synthetic */ c(SeekBar seekBar) {
        this.f32110a = seekBar;
    }

    public final void onClick(View view) {
        this.f32110a.incrementProgressBy(-1);
    }
}
