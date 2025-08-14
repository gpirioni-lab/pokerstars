package com.google.firebase.concurrent;

public final /* synthetic */ class x implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ LimitedConcurrencyExecutor f17786a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17787b;

    public /* synthetic */ x(LimitedConcurrencyExecutor limitedConcurrencyExecutor, Runnable runnable) {
        this.f17786a = limitedConcurrencyExecutor;
        this.f17787b = runnable;
    }

    public final void run() {
        this.f17786a.lambda$decorate$0(this.f17787b);
    }
}
