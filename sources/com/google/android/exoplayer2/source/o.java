package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSourceEventListener;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16910a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16911b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16912c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16913d;

    public /* synthetic */ o(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16910a = eventDispatcher;
        this.f16911b = mediaSourceEventListener;
        this.f16912c = loadEventInfo;
        this.f16913d = mediaLoadData;
    }

    public final void run() {
        this.f16910a.lambda$loadStarted$0(this.f16911b, this.f16912c, this.f16913d);
    }
}
