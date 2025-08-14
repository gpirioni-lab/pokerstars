package com.pokerstars.mpcocos;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f32072a;

    public /* synthetic */ a(long j10) {
        this.f32072a = j10;
    }

    public final void run() {
        CocosDemoGameManager.closeGameNative(this.f32072a);
    }
}
