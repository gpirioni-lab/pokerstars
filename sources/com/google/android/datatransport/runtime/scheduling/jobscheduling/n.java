package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class n implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WorkInitializer f10698a;

    public /* synthetic */ n(WorkInitializer workInitializer) {
        this.f10698a = workInitializer;
    }

    public final Object execute() {
        return this.f10698a.lambda$ensureContextsScheduled$0();
    }
}
