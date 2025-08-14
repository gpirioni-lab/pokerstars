package com.google.android.datatransport.runtime.scheduling.jobscheduling;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WorkInitializer f10699a;

    public /* synthetic */ o(WorkInitializer workInitializer) {
        this.f10699a = workInitializer;
    }

    public final void run() {
        this.f10699a.lambda$ensureContextsScheduled$1();
    }
}
