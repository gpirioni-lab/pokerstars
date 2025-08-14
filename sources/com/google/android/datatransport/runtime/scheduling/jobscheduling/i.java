package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class i implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10687a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10688b;

    public /* synthetic */ i(Uploader uploader, TransportContext transportContext) {
        this.f10687a = uploader;
        this.f10688b = transportContext;
    }

    public final Object execute() {
        return this.f10687a.lambda$logAndUpdateState$3(this.f10688b);
    }
}
