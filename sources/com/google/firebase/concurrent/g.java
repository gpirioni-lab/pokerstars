package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17761a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17762b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f17763c;

    public /* synthetic */ g(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.f17761a = delegatingScheduledExecutorService;
        this.f17762b = runnable;
        this.f17763c = completer;
    }

    public final void run() {
        this.f17761a.lambda$scheduleAtFixedRate$7(this.f17762b, this.f17763c);
    }
}
