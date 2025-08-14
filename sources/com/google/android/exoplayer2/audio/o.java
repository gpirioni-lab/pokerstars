package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16612a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f16613b;

    public /* synthetic */ o(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.f16612a = eventDispatcher;
        this.f16613b = exc;
    }

    public final void run() {
        this.f16612a.lambda$audioSinkError$8(this.f16613b);
    }
}
