package com.google.android.exoplayer2.ui;

import android.view.View;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlView f17003a;

    public /* synthetic */ l(StyledPlayerControlView styledPlayerControlView) {
        this.f17003a = styledPlayerControlView;
    }

    public final void onClick(View view) {
        this.f17003a.onFullScreenButtonClicked(view);
    }
}
