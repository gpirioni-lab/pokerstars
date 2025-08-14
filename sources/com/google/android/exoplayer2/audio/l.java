package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16605b;

    public /* synthetic */ l(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
        this.f16604a = eventDispatcher;
        this.f16605b = decoderCounters;
    }

    public final void run() {
        this.f16604a.lambda$disabled$6(this.f16605b);
    }
}
