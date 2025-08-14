package com.google.android.exoplayer2;

import com.google.android.exoplayer2.AudioFocusManager;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AudioFocusManager.AudioFocusListener f16630a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16631b;

    public /* synthetic */ d(AudioFocusManager.AudioFocusListener audioFocusListener, int i10) {
        this.f16630a = audioFocusListener;
        this.f16631b = i10;
    }

    public final void run() {
        this.f16630a.lambda$onAudioFocusChange$0(this.f16631b);
    }
}
