package com.google.firebase.perf.metrics;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppStartTrace f17899a;

    public /* synthetic */ c(AppStartTrace appStartTrace) {
        this.f17899a = appStartTrace;
    }

    public final void run() {
        this.f17899a.recordPreDraw();
    }
}
