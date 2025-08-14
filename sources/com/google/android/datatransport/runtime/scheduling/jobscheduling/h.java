package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class h implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10685a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10686b;

    public /* synthetic */ h(Uploader uploader, TransportContext transportContext) {
        this.f10685a = uploader;
        this.f10686b = transportContext;
    }

    public final Object execute() {
        return this.f10685a.lambda$logAndUpdateState$2(this.f10686b);
    }
}
