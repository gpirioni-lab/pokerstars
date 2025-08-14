package com.google.android.exoplayer2.util;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17043a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f17044b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AsyncFunction f17045c;

    public /* synthetic */ p(ListenableFuture listenableFuture, SettableFuture settableFuture, AsyncFunction asyncFunction) {
        this.f17043a = listenableFuture;
        this.f17044b = settableFuture;
        this.f17045c = asyncFunction;
    }

    public final void run() {
        Util.lambda$transformFutureAsync$2(this.f17043a, this.f17044b, this.f17045c);
    }
}
