package com.urbanairship.util;

import com.urbanairship.util.RetryingExecutor;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RetryingExecutor.a f38087a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RetryingExecutor.Operation f38088b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f38089c;

    public /* synthetic */ d(RetryingExecutor.a aVar, RetryingExecutor.Operation operation, long j10) {
        this.f38087a = aVar;
        this.f38088b = operation;
        this.f38089c = j10;
    }

    public final void run() {
        this.f38087a.b(this.f38088b, this.f38089c);
    }
}
