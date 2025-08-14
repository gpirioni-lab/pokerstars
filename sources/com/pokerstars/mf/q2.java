package com.pokerstars.mf;

public final /* synthetic */ class q2 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MfLobbyService f31548a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o3 f31549b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f31550c;

    public /* synthetic */ q2(MfLobbyService mfLobbyService, o3 o3Var, long j10) {
        this.f31548a = mfLobbyService;
        this.f31549b = o3Var;
        this.f31550c = j10;
    }

    public final void run() {
        this.f31548a.o2(this.f31549b, this.f31550c);
    }
}
