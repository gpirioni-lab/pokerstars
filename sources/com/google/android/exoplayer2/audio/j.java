package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16600a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16601b;

    public /* synthetic */ j(AudioRendererEventListener.EventDispatcher eventDispatcher, boolean z10) {
        this.f16600a = eventDispatcher;
        this.f16601b = z10;
    }

    public final void run() {
        this.f16600a.lambda$skipSilenceEnabledChanged$7(this.f16601b);
    }
}
