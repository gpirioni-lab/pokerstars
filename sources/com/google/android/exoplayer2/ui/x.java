package com.google.android.exoplayer2.ui;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlViewLayoutManager f17018a;

    public /* synthetic */ x(StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager) {
        this.f17018a = styledPlayerControlViewLayoutManager;
    }

    public final void run() {
        this.f17018a.onLayoutWidthChanged();
    }
}
