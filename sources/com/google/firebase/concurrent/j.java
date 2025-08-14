package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17773a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17774b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f17775c;

    public /* synthetic */ j(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, DelegatingScheduledFuture.Completer completer) {
        this.f17773a = delegatingScheduledExecutorService;
        this.f17774b = runnable;
        this.f17775c = completer;
    }

    public final void run() {
        this.f17773a.lambda$scheduleWithFixedDelay$10(this.f17774b, this.f17775c);
    }
}
