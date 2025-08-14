package com.google.android.exoplayer2.source;

public final /* synthetic */ class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressiveMediaPeriod f16948a;

    public /* synthetic */ u(ProgressiveMediaPeriod progressiveMediaPeriod) {
        this.f16948a = progressiveMediaPeriod;
    }

    public final void run() {
        this.f16948a.maybeFinishPrepare();
    }
}
