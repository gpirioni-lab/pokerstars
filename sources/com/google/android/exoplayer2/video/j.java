package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17066a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoSize f17067b;

    public /* synthetic */ j(VideoRendererEventListener.EventDispatcher eventDispatcher, VideoSize videoSize) {
        this.f17066a = eventDispatcher;
        this.f17067b = videoSize;
    }

    public final void run() {
        this.f17066a.lambda$videoSizeChanged$5(this.f17067b);
    }
}
