package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class b implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17747a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f17748b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17749c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17750d;

    public /* synthetic */ b(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Callable callable, long j10, TimeUnit timeUnit) {
        this.f17747a = delegatingScheduledExecutorService;
        this.f17748b = callable;
        this.f17749c = j10;
        this.f17750d = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f17747a.lambda$schedule$5(this.f17748b, this.f17749c, this.f17750d, completer);
    }
}
