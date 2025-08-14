package com.google.android.exoplayer2.source.dash;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DashMediaSource f16891a;

    public /* synthetic */ b(DashMediaSource dashMediaSource) {
        this.f16891a = dashMediaSource;
    }

    public final void run() {
        this.f16891a.startLoadingManifest();
    }
}
