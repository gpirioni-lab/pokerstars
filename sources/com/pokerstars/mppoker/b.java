package com.pokerstars.mppoker;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f32097a;

    public /* synthetic */ b(long j10) {
        this.f32097a = j10;
    }

    public final void run() {
        GameViewManager.closeGameNative(this.f32097a);
    }
}
