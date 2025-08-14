package com.google.android.exoplayer2;

import com.google.common.util.concurrent.ListenableFuture;

public final /* synthetic */ class k5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16742a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f16743b;

    public /* synthetic */ k5(SimpleBasePlayer simpleBasePlayer, ListenableFuture listenableFuture) {
        this.f16742a = simpleBasePlayer;
        this.f16743b = listenableFuture;
    }

    public final void run() {
        this.f16742a.lambda$updateStateForPendingOperation$61(this.f16743b);
    }
}
