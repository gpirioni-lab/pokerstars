package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class k implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10693a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Iterable f10694b;

    public /* synthetic */ k(Uploader uploader, Iterable iterable) {
        this.f10693a = uploader;
        this.f10694b = iterable;
    }

    public final Object execute() {
        return this.f10693a.lambda$logAndUpdateState$5(this.f10694b);
    }
}
