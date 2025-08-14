package com.pokerstars.mpsrv.impl;

import com.pokerstars.mpsrv.impl.SrvAppDelegateImpl;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SrvAppDelegateImpl.AppLifecycleTracker f32184a;

    public /* synthetic */ c(SrvAppDelegateImpl.AppLifecycleTracker appLifecycleTracker) {
        this.f32184a = appLifecycleTracker;
    }

    public final void run() {
        this.f32184a.lambda$onActivityStopped$0();
    }
}
