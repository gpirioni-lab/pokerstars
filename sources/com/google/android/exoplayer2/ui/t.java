package com.google.android.exoplayer2.ui;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlViewLayoutManager f17014a;

    public /* synthetic */ t(StyledPlayerControlViewLayoutManager styledPlayerControlViewLayoutManager) {
        this.f17014a = styledPlayerControlViewLayoutManager;
    }

    public final void run() {
        this.f17014a.updateLayoutForSizeChange();
    }
}
