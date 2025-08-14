package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16608a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16609b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16610c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16611d;

    public /* synthetic */ n(AudioRendererEventListener.EventDispatcher eventDispatcher, int i10, long j10, long j11) {
        this.f16608a = eventDispatcher;
        this.f16609b = i10;
        this.f16610c = j10;
        this.f16611d = j11;
    }

    public final void run() {
        this.f16608a.lambda$underrun$4(this.f16609b, this.f16610c, this.f16611d);
    }
}
