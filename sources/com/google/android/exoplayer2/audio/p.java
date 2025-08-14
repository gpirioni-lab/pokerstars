package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.audio.AudioRendererEventListener;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioRendererEventListener.EventDispatcher f16614a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f16615b;

    public /* synthetic */ p(AudioRendererEventListener.EventDispatcher eventDispatcher, Exception exc) {
        this.f16614a = eventDispatcher;
        this.f16615b = exc;
    }

    public final void run() {
        this.f16614a.lambda$audioCodecError$9(this.f16615b);
    }
}
