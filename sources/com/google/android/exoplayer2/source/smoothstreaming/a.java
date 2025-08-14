package com.google.android.exoplayer2.source.smoothstreaming;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SsMediaSource f16943a;

    public /* synthetic */ a(SsMediaSource ssMediaSource) {
        this.f16943a = ssMediaSource;
    }

    public final void run() {
        this.f16943a.startLoadingManifest();
    }
}
