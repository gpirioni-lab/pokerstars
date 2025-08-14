package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16606a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16607b;

    public /* synthetic */ m(AudioRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
        this.f16606a = eventDispatcher;
        this.f16607b = decoderCounters;
    }

    public final void run() {
        this.f16606a.lambda$enabled$0(this.f16607b);
    }
}
