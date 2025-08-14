package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class y implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f17788a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17789b;

    public /* synthetic */ y(Runnable runnable, Object obj) {
        this.f17788a = runnable;
        this.f17789b = obj;
    }

    public final Object call() {
        return this.f17788a.run();
    }
}
