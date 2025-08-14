package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17079a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17080b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17081c;

    public /* synthetic */ o(VideoRendererEventListener.EventDispatcher eventDispatcher, int i10, long j10) {
        this.f17079a = eventDispatcher;
        this.f17080b = i10;
        this.f17081c = j10;
    }

    public final void run() {
        this.f17079a.lambda$droppedFrames$3(this.f17080b, this.f17081c);
    }
}
