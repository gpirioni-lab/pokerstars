package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16594a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16595b;

    public /* synthetic */ h(AudioRendererEventListener.EventDispatcher eventDispatcher, String str) {
        this.f16594a = eventDispatcher;
        this.f16595b = str;
    }

    public final void run() {
        this.f16594a.lambda$decoderReleased$5(this.f16595b);
    }
}
