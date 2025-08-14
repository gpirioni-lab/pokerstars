package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.MediaLoadData;

public final /* synthetic */ class p2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16824a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16825b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16826c;

    public /* synthetic */ p2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, MediaLoadData mediaLoadData) {
        this.f16824a = forwardingEventListener;
        this.f16825b = pair;
        this.f16826c = mediaLoadData;
    }

    public final void run() {
        this.f16824a.lambda$onDownstreamFormatChanged$5(this.f16825b, this.f16826c);
    }
}
