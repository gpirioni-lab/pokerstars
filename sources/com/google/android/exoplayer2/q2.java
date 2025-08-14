package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;

public final /* synthetic */ class q2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16834a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16835b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16836c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16837d;

    public /* synthetic */ q2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16834a = forwardingEventListener;
        this.f16835b = pair;
        this.f16836c = loadEventInfo;
        this.f16837d = mediaLoadData;
    }

    public final void run() {
        this.f16834a.lambda$onLoadCanceled$2(this.f16835b, this.f16836c, this.f16837d);
    }
}
