package com.google.firebase.heartbeatinfo;

import java.util.concurrent.Callable;

public final /* synthetic */ class b implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultHeartBeatController f17830a;

    public /* synthetic */ b(DefaultHeartBeatController defaultHeartBeatController) {
        this.f17830a = defaultHeartBeatController;
    }

    public final Object call() {
        return this.f17830a.lambda$registerHeartBeat$0();
    }
}
