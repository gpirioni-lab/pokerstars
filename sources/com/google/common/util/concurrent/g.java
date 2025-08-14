package com.google.common.util.concurrent;

import com.google.common.util.concurrent.ExecutionSequencer;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrustedListenableFutureTask f17710a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f17711b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17712c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f17713d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ExecutionSequencer.TaskNonReentrantExecutor f17714e;

    public /* synthetic */ g(TrustedListenableFutureTask trustedListenableFutureTask, SettableFuture settableFuture, ListenableFuture listenableFuture, ListenableFuture listenableFuture2, ExecutionSequencer.TaskNonReentrantExecutor taskNonReentrantExecutor) {
        this.f17710a = trustedListenableFutureTask;
        this.f17711b = settableFuture;
        this.f17712c = listenableFuture;
        this.f17713d = listenableFuture2;
        this.f17714e = taskNonReentrantExecutor;
    }

    public final void run() {
        ExecutionSequencer.lambda$submitAsync$0(this.f17710a, this.f17711b, this.f17712c, this.f17713d, this.f17714e);
    }
}
