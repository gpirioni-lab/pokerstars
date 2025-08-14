package com.google.android.exoplayer2.util;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f17041a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17042b;

    public /* synthetic */ o(SettableFuture settableFuture, ListenableFuture listenableFuture) {
        this.f17041a = settableFuture;
        this.f17042b = listenableFuture;
    }

    public final void run() {
        Util.lambda$transformFutureAsync$1(this.f17041a, this.f17042b);
    }
}
