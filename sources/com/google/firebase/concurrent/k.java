package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final /* synthetic */ class k implements DelegatingScheduledFuture.Resolver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17777b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17778c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17779d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TimeUnit f17780e;

    public /* synthetic */ k(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        this.f17776a = delegatingScheduledExecutorService;
        this.f17777b = runnable;
        this.f17778c = j10;
        this.f17779d = j11;
        this.f17780e = timeUnit;
    }

    public final ScheduledFuture addCompleter(DelegatingScheduledFuture.Completer completer) {
        return this.f17776a.lambda$scheduleAtFixedRate$8(this.f17777b, this.f17778c, this.f17779d, this.f17780e, completer);
    }
}
