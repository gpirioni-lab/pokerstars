package com.google.android.exoplayer2.source;

public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProgressiveMediaPeriod f16950a;

    public /* synthetic */ w(ProgressiveMediaPeriod progressiveMediaPeriod) {
        this.f16950a = progressiveMediaPeriod;
    }

    public final void run() {
        this.f16950a.lambda$onLengthKnown$2();
    }
}
