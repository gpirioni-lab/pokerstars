package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;

public final /* synthetic */ class l2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16748b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16749c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16750d;

    public /* synthetic */ l2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16747a = forwardingEventListener;
        this.f16748b = pair;
        this.f16749c = loadEventInfo;
        this.f16750d = mediaLoadData;
    }

    public final void run() {
        this.f16747a.lambda$onLoadStarted$0(this.f16748b, this.f16749c, this.f16750d);
    }
}
