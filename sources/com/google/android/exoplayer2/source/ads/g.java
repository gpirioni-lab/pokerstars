package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import java.io.IOException;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AdsMediaSource.AdPrepareListener f16878a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSource.MediaPeriodId f16879b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ IOException f16880c;

    public /* synthetic */ g(AdsMediaSource.AdPrepareListener adPrepareListener, MediaSource.MediaPeriodId mediaPeriodId, IOException iOException) {
        this.f16878a = adPrepareListener;
        this.f16879b = mediaPeriodId;
        this.f16880c = iOException;
    }

    public final void run() {
        this.f16878a.lambda$onPrepareError$1(this.f16879b, this.f16880c);
    }
}
