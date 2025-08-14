package com.google.common.eventbus;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subscriber f17649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17650b;

    public /* synthetic */ a(Subscriber subscriber, Object obj) {
        this.f17649a = subscriber;
        this.f17650b = obj;
    }

    public final void run() {
        this.f17649a.lambda$dispatchEvent$0(this.f17650b);
    }
}
