package com.google.android.exoplayer2;

import android.util.Pair;
import com.google.android.exoplayer2.MediaSourceList;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import java.io.IOException;

public final /* synthetic */ class o2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceList.ForwardingEventListener f16793a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Pair f16794b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16795c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16796d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ IOException f16797e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f16798f;

    public /* synthetic */ o2(MediaSourceList.ForwardingEventListener forwardingEventListener, Pair pair, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z10) {
        this.f16793a = forwardingEventListener;
        this.f16794b = pair;
        this.f16795c = loadEventInfo;
        this.f16796d = mediaLoadData;
        this.f16797e = iOException;
        this.f16798f = z10;
    }

    public final void run() {
        this.f16793a.lambda$onLoadError$3(this.f16794b, this.f16795c, this.f16796d, this.f16797e, this.f16798f);
    }
}
