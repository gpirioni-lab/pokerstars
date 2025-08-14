package com.google.android.exoplayer2.source.rtsp;

import android.os.HandlerThread;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ HandlerThread f16938a;

    public /* synthetic */ k(HandlerThread handlerThread) {
        this.f16938a = handlerThread;
    }

    public final void run() {
        this.f16938a.quit();
    }
}
