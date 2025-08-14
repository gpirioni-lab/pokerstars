package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.MediaLoadData;

public final /* synthetic */ class t2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16959c;

    public /* synthetic */ t2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData) {
        this.f16957a = forwardingEventListener;
        this.f16958b = pair;
        this.f16959c = mediaLoadData;
    }

    public final void run() {
        this.f16957a.lambda$onUpstreamDiscarded$4(this.f16958b, this.f16959c);
    }
}
