package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.AdPrepareListener f16876a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSource.MediaPeriodId f16877b;

    public /* synthetic */ f(AdsMediaSource.AdPrepareListener adPrepareListener, MediaSource.MediaPeriodId mediaPeriodId) {
        this.f16876a = adPrepareListener;
        this.f16877b = mediaPeriodId;
    }

    public final void run() {
        this.f16876a.lambda$onPrepareComplete$0(this.f16877b);
    }
}
