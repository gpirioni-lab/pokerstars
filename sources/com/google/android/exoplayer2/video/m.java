package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17074a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f17075b;

    public /* synthetic */ m(VideoRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.f17074a = eventDispatcher;
        this.f17075b = exc;
    }

    public final void run() {
        this.f17074a.lambda$videoCodecError$9(this.f17075b);
    }
}
