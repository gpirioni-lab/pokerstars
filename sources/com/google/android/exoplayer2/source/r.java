package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSourceEventListener;

public final /* synthetic */ class r implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16923a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16924b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16925c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16926d;

    public /* synthetic */ r(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16923a = eventDispatcher;
        this.f16924b = mediaSourceEventListener;
        this.f16925c = loadEventInfo;
        this.f16926d = mediaLoadData;
    }

    public final void run() {
        this.f16923a.lambda$loadCompleted$1(this.f16924b, this.f16925c, this.f16926d);
    }
}
