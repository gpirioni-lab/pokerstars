package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17781a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17782b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f17783c;

    public /* synthetic */ l(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.f17781a = delegatingScheduledExecutorService;
        this.f17782b = runnable;
        this.f17783c = completer;
    }

    public final void run() {
        this.f17781a.lambda$schedule$1(this.f17782b, this.f17783c);
    }
}
