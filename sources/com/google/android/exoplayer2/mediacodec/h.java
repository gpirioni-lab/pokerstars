package com.google.android.exoplayer2.mediacodec;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AsynchronousMediaCodecCallback f16772a;

    public /* synthetic */ h(AsynchronousMediaCodecCallback asynchronousMediaCodecCallback) {
        this.f16772a = asynchronousMediaCodecCallback;
    }

    public final void run() {
        this.f16772a.onFlushCompleted();
    }
}
