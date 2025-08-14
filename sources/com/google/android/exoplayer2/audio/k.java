package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16602a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16603b;

    public /* synthetic */ k(AudioRendererEventListener.EventDispatcher eventDispatcher, long j10) {
        this.f16602a = eventDispatcher;
        this.f16603b = j10;
    }

    public final void run() {
        this.f16602a.lambda$positionAdvancing$3(this.f16603b);
    }
}
