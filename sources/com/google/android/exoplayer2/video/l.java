package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.video.VideoRendererEventListener;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoRendererEventListener.EventDispatcher f17071a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Format f17072b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DecoderReuseEvaluation f17073c;

    public /* synthetic */ l(VideoRendererEventListener.EventDispatcher eventDispatcher, Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
        this.f17071a = eventDispatcher;
        this.f17072b = format;
        this.f17073c = decoderReuseEvaluation;
    }

    public final void run() {
        this.f17071a.lambda$inputFormatChanged$2(this.f17072b, this.f17073c);
    }
}
