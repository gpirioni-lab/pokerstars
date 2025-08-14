package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class h implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17764a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17765b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17766c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17767d;

    public /* synthetic */ h(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, TimeUnit timeUnit) {
        this.f17764a = delegatingScheduledExecutorService;
        this.f17765b = runnable;
        this.f17766c = j10;
        this.f17767d = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f17764a.lambda$schedule$2(this.f17765b, this.f17766c, this.f17767d, completer);
    }
}
