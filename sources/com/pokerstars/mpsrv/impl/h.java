package com.pokerstars.mpsrv.impl;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f32187a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f32188b;

    public /* synthetic */ h(Runnable runnable, Runnable runnable2) {
        this.f32187a = runnable;
        this.f32188b = runnable2;
    }

    public final void run() {
        SrvApplicationImpl.lambda$executeAsync$0(this.f32187a, this.f32188b);
    }
}
