package com.pokerstars.mppoker;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f32096a;

    public /* synthetic */ a(long j10) {
        this.f32096a = j10;
    }

    public final void run() {
        GameViewManager._requestCloseGame(this.f32096a);
    }
}
