package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class f implements AsyncCallable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ListeningExecutorService f17708a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f17709b;

    public /* synthetic */ f(ListeningExecutorService listeningExecutorService, Callable callable) {
        this.f17708a = listeningExecutorService;
        this.f17709b = callable;
    }

    public final ListenableFuture call() {
        return this.f17708a.submit(this.f17709b);
    }
}
