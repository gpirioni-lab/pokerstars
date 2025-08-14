package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class d implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10675b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f10676c;

    public /* synthetic */ d(Uploader uploader, TransportContext transportContext, long j10) {
        this.f10674a = uploader;
        this.f10675b = transportContext;
        this.f10676c = j10;
    }

    public final Object execute() {
        return this.f10674a.lambda$logAndUpdateState$8(this.f10675b, this.f10676c);
    }
}
