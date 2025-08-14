package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;

public final /* synthetic */ class w2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f17092a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f17093b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f17094c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f17095d;

    public /* synthetic */ w2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f17092a = forwardingEventListener;
        this.f17093b = pair;
        this.f17094c = loadEventInfo;
        this.f17095d = mediaLoadData;
    }

    public final void run() {
        this.f17092a.lambda$onLoadCompleted$1(this.f17093b, this.f17094c, this.f17095d);
    }
}
