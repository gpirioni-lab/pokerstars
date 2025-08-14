package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.ads.AdsMediaSource;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource f16872a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.ComponentListener f16873b;

    public /* synthetic */ d(AdsMediaSource adsMediaSource, AdsMediaSource.ComponentListener componentListener) {
        this.f16872a = adsMediaSource;
        this.f16873b = componentListener;
    }

    public final void run() {
        this.f16872a.lambda$releaseSourceInternal$1(this.f16873b);
    }
}
