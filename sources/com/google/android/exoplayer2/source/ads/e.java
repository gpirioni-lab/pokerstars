package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.ads.AdsMediaSource;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource f16874a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f16875b;

    public /* synthetic */ e(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener) {
        this.f16874a = adsMediaSource;
        this.f16875b = componentListener;
    }

    public final void run() {
        this.f16874a.lambda$prepareSourceInternal$0(this.f16875b);
    }
}
