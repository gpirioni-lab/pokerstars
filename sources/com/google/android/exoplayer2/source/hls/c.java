package com.google.android.exoplayer2.source.hls;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HlsSampleStreamWrapper f16905a;

    public /* synthetic */ c(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.f16905a = hlsSampleStreamWrapper;
    }

    public final void run() {
        this.f16905a.onTracksEnded();
    }
}
