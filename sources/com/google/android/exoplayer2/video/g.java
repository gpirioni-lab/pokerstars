package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17060a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f17061b;

    public /* synthetic */ g(VideoRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
        this.f17060a = eventDispatcher;
        this.f17061b = decoderCounters;
    }

    public final void run() {
        this.f17060a.lambda$disabled$8(this.f17061b);
    }
}
