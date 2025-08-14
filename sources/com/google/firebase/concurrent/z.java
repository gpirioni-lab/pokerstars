package com.google.firebase.concurrent;

import java.util.concurrent.Callable;

public final /* synthetic */ class z implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f17790a;

    public /* synthetic */ z(Runnable runnable) {
        this.f17790a = runnable;
    }

    public final Object call() {
        return this.f17790a.run();
    }
}
