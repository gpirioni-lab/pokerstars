package com.google.firebase.perf.transport;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransportManager f17924a;

    public /* synthetic */ c(TransportManager transportManager) {
        this.f17924a = transportManager;
    }

    public final void run() {
        this.f17924a.syncInit();
    }
}
