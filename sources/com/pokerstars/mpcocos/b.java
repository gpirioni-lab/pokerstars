package com.pokerstars.mpcocos;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f32073a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f32074b;

    public /* synthetic */ b(long j10, Runnable runnable) {
        this.f32073a = j10;
        this.f32074b = runnable;
    }

    public final void run() {
        CocosDirector.lambda$closeGame$1(this.f32073a, this.f32074b);
    }
}
