package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f17808a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Executor f17809b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f17810c;

    public /* synthetic */ k(Callable callable, Executor executor, TaskCompletionSource taskCompletionSource) {
        this.f17808a = callable;
        this.f17809b = executor;
        this.f17810c = taskCompletionSource;
    }

    public final void run() {
        Utils.lambda$callTask$3(this.f17808a, this.f17809b, this.f17810c);
    }
}
