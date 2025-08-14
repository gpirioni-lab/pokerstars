package com.google.android.exoplayer2.ui;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlayerControlView f16991a;

    public /* synthetic */ d(PlayerControlView playerControlView) {
        this.f16991a = playerControlView;
    }

    public final void run() {
        this.f16991a.updateProgress();
    }
}
