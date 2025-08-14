package com.google.android.exoplayer2;

import java.util.concurrent.Executor;

public final /* synthetic */ class l5 implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16754a;

    public /* synthetic */ l5(SimpleBasePlayer simpleBasePlayer) {
        this.f16754a = simpleBasePlayer;
    }

    public final void execute(Runnable runnable) {
        this.f16754a.postOrRunOnApplicationHandler(runnable);
    }
}
