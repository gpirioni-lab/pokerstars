package com.google.android.exoplayer2.ui;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StyledPlayerControlView f17001a;

    public /* synthetic */ k(StyledPlayerControlView styledPlayerControlView) {
        this.f17001a = styledPlayerControlView;
    }

    public final void run() {
        this.f17001a.updateProgress();
    }
}
