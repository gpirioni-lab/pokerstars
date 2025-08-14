package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16616a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16617b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16618c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16619d;

    public /* synthetic */ q(AudioRendererEventListener.EventDispatcher eventDispatcher, String str, long j10, long j11) {
        this.f16616a = eventDispatcher;
        this.f16617b = str;
        this.f16618c = j10;
        this.f16619d = j11;
    }

    public final void run() {
        this.f16616a.lambda$decoderInitialized$1(this.f16617b, this.f16618c, this.f16619d);
    }
}
