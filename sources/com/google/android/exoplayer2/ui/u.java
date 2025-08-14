package com.google.android.exoplayer2.ui;

import android.view.View;

public final /* synthetic */ class u implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlViewLayoutManager f17015a;

    public /* synthetic */ u(StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager) {
        this.f17015a = styledPlayerControlViewLayoutManager;
    }

    public final void onClick(View view) {
        this.f17015a.onOverflowButtonClick(view);
    }
}
