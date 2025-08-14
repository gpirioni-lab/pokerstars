package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.MediaSourceEventListener;
import java.io.IOException;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener.EventDispatcher f16917a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaSourceEventListener f16918b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16919c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16920d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ IOException f16921e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f16922f;

    public /* synthetic */ q(MediaSourceEventListener.EventDispatcher eventDispatcher, MediaSourceEventListener mediaSourceEventListener, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData, IOException iOException, boolean z10) {
        this.f16917a = eventDispatcher;
        this.f16918b = mediaSourceEventListener;
        this.f16919c = loadEventInfo;
        this.f16920d = mediaLoadData;
        this.f16921e = iOException;
        this.f16922f = z10;
    }

    public final void run() {
        this.f16917a.lambda$loadError$3(this.f16918b, this.f16919c, this.f16920d, this.f16921e, this.f16922f);
    }
}
