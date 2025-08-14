package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class b0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f17751a;

    public /* synthetic */ b0(Runnable runnable) {
        this.f17751a = runnable;
    }

    public final Object call() {
        return this.f17751a.run();
    }
}
