package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17064a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17065b;

    public /* synthetic */ i(VideoRendererEventListener.EventDispatcher eventDispatcher, String str) {
        this.f17064a = eventDispatcher;
        this.f17065b = str;
    }

    public final void run() {
        this.f17064a.lambda$decoderReleased$7(this.f17065b);
    }
}
