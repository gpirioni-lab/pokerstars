package com.google.android.exoplayer2.source.rtsp;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtspMediaPeriod f16933a;

    public /* synthetic */ f(RtspMediaPeriod rtspMediaPeriod) {
        this.f16933a = rtspMediaPeriod;
    }

    public final void run() {
        this.f16933a.maybeFinishPrepare();
    }
}
