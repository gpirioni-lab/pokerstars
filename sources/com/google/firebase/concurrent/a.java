package com.google.firebase.concurrent;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CustomThreadFactory f17743a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f17744b;

    public /* synthetic */ a(CustomThreadFactory customThreadFactory, Runnable runnable) {
        this.f17743a = customThreadFactory;
        this.f17744b = runnable;
    }

    public final void run() {
        this.f17743a.lambda$newThread$0(this.f17744b);
    }
}
