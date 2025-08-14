package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17068a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f17069b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f17070c;

    public /* synthetic */ k(VideoRendererEventListener.EventDispatcher eventDispatcher, long j10, int i10) {
        this.f17068a = eventDispatcher;
        this.f17069b = j10;
        this.f17070c = i10;
    }

    public final void run() {
        this.f17068a.lambda$reportVideoFrameProcessingOffset$4(this.f17069b, this.f17070c);
    }
}
