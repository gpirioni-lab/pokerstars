package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16596a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Format f16597b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DecoderReuseEvaluation f16598c;

    public /* synthetic */ i(AudioRendererEventListener.EventDispatcher eventDispatcher, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        this.f16596a = eventDispatcher;
        this.f16597b = format;
        this.f16598c = decoderReuseEvaluation;
    }

    public final void run() {
        this.f16596a.lambda$inputFormatChanged$2(this.f16597b, this.f16598c);
    }
}
