package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.ads.AdsMediaSource;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f16881a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdPlaybackState f16882b;

    public /* synthetic */ h(AdsMediaSource.ComponentListener componentListener, AdPlaybackState adPlaybackState) {
        this.f16881a = componentListener;
        this.f16882b = adPlaybackState;
    }

    public final void run() {
        this.f16881a.lambda$onAdPlaybackState$0(this.f16882b);
    }
}
