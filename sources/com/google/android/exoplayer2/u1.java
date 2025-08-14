package com.google.android.exoplayer2;

public final /* synthetic */ class u1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImplInternal f16980a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlayerMessage f16981b;

    public /* synthetic */ u1(ExoPlayerImplInternal exoPlayerImplInternal, PlayerMessage playerMessage) {
        this.f16980a = exoPlayerImplInternal;
        this.f16981b = playerMessage;
    }

    public final void run() {
        this.f16980a.lambda$sendMessageToTargetThread$1(this.f16981b);
    }
}
