package com.google.android.exoplayer2.source.rtsp;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RtspMediaPeriod f16932a;

    public /* synthetic */ e(RtspMediaPeriod rtspMediaPeriod) {
        this.f16932a = rtspMediaPeriod;
    }

    public final void run() {
        this.f16932a.maybeFinishPrepare();
    }
}
