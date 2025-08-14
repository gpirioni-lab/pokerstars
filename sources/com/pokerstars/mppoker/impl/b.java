package com.pokerstars.mppoker.impl;

import android.view.View;
import android.widget.SeekBar;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SeekBar f32105a;

    public /* synthetic */ b(SeekBar seekBar) {
        this.f32105a = seekBar;
    }

    public final void onClick(View view) {
        this.f32105a.incrementProgressBy(1);
    }
}
