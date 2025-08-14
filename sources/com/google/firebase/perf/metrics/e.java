package com.google.firebase.perf.metrics;

public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppStartTrace f17901a;

    public /* synthetic */ e(AppStartTrace appStartTrace) {
        this.f17901a = appStartTrace;
    }

    public final void run() {
        this.f17901a.logAppStartTrace();
    }
}
