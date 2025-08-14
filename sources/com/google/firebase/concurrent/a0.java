package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class a0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f17745a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17746b;

    public /* synthetic */ a0(Runnable runnable, Object obj) {
        this.f17745a = runnable;
        this.f17746b = obj;
    }

    public final Object call() {
        return this.f17745a.run();
    }
}
