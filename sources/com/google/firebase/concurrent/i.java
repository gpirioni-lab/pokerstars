package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class i implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17768a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17769b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17770c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17771d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17772e;

    public /* synthetic */ i(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f17768a = delegatingScheduledExecutorService;
        this.f17769b = runnable;
        this.f17770c = j10;
        this.f17771d = j11;
        this.f17772e = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f17768a.lambda$scheduleWithFixedDelay$11(this.f17769b, this.f17770c, this.f17771d, this.f17772e, completer);
    }
}
