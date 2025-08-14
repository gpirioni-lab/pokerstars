package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceEventListener;

public final /* synthetic */ class t implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16944a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16945b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaSource.MediaPeriodId f16946c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16947d;

    public /* synthetic */ t(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, MediaSource.MediaPeriodId mediaPeriodId, MediaLoadData mediaLoadData) {
        this.f16944a = eventDispatcher;
        this.f16945b = mediaSourceEventListener;
        this.f16946c = mediaPeriodId;
        this.f16947d = mediaLoadData;
    }

    public final void run() {
        this.f16944a.lambda$upstreamDiscarded$4(this.f16945b, this.f16946c, this.f16947d);
    }
}
