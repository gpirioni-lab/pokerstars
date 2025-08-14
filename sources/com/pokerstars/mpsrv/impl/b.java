package com.pokerstars.mpsrv.impl;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SrvAppDelegateImpl f32183a;

    public /* synthetic */ b(SrvAppDelegateImpl srvAppDelegateImpl) {
        this.f32183a = srvAppDelegateImpl;
    }

    public final void run() {
        this.f32183a.invoke();
    }
}
