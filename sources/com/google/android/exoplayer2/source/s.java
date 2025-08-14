package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSourceEventListener;

public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16939a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16940b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16941c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16942d;

    public /* synthetic */ s(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16939a = eventDispatcher;
        this.f16940b = mediaSourceEventListener;
        this.f16941c = loadEventInfo;
        this.f16942d = mediaLoadData;
    }

    public final void run() {
        this.f16939a.lambda$loadCanceled$2(this.f16940b, this.f16941c, this.f16942d);
    }
}
