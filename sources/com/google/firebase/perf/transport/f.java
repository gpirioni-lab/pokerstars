package com.google.firebase.perf.transport;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransportManager f17929a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PendingPerfEvent f17930b;

    public /* synthetic */ f(TransportManager transportManager, PendingPerfEvent pendingPerfEvent) {
        this.f17929a = transportManager;
        this.f17930b = pendingPerfEvent;
    }

    public final void run() {
        this.f17929a.lambda$finishInitialization$0(this.f17930b);
    }
}
