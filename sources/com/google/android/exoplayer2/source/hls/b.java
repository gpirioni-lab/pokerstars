package com.google.android.exoplayer2.source.hls;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HlsSampleStreamWrapper f16904a;

    public /* synthetic */ b(HlsSampleStreamWrapper hlsSampleStreamWrapper) {
        this.f16904a = hlsSampleStreamWrapper;
    }

    public final void run() {
        this.f16904a.maybeFinishPrepare();
    }
}
