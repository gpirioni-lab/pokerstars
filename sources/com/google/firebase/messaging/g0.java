package com.google.firebase.messaging;

import com.google.firebase.messaging.WithinAppServiceConnection;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WithinAppServiceConnection.BindRequest f17867a;

    public /* synthetic */ g0(WithinAppServiceConnection.BindRequest bindRequest) {
        this.f17867a = bindRequest;
    }

    public final void run() {
        this.f17867a.lambda$arrangeTimeout$0();
    }
}
