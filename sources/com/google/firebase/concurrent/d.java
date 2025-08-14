package com.google.firebase.concurrent;

import com.google.firebase.concurrent.DelegatingScheduledFuture;
import java.util.concurrent.Callable;

public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledExecutorService f17754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f17755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DelegatingScheduledFuture.Completer f17756c;

    public /* synthetic */ d(DelegatingScheduledExecutorService delegatingScheduledExecutorService, Callable callable, DelegatingScheduledFuture.Completer completer) {
        this.f17754a = delegatingScheduledExecutorService;
        this.f17755b = callable;
        this.f17756c = completer;
    }

    public final Object call() {
        return this.f17754a.lambda$schedule$4(this.f17755b, this.f17756c);
    }
}
