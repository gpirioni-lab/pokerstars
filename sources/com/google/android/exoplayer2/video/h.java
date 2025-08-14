package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17062a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f17063b;

    public /* synthetic */ h(VideoRendererEventListener.EventDispatcher eventDispatcher, DecoderCounters decoderCounters) {
        this.f17062a = eventDispatcher;
        this.f17063b = decoderCounters;
    }

    public final void run() {
        this.f17062a.lambda$enabled$0(this.f17063b);
    }
}
