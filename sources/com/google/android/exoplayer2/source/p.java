package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSourceEventListener;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16915b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16916c;

    public /* synthetic */ p(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, MediaLoadData mediaLoadData) {
        this.f16914a = eventDispatcher;
        this.f16915b = mediaSourceEventListener;
        this.f16916c = mediaLoadData;
    }

    public final void run() {
        this.f16914a.lambda$downstreamFormatChanged$5(this.f16915b, this.f16916c);
    }
}
