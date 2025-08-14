package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17076a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17077b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17078c;

    public /* synthetic */ n(VideoRendererEventListener.EventDispatcher eventDispatcher, Object obj, long j10) {
        this.f17076a = eventDispatcher;
        this.f17077b = obj;
        this.f17078c = j10;
    }

    public final void run() {
        this.f17076a.lambda$renderedFirstFrame$6(this.f17077b, this.f17078c);
    }
}
