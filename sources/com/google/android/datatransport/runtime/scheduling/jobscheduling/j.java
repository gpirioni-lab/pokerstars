package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class j implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10689a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Iterable f10690b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10691c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f10692d;

    public /* synthetic */ j(Uploader uploader, Iterable iterable, TransportContext transportContext, long j10) {
        this.f10689a = uploader;
        this.f10690b = iterable;
        this.f10691c = transportContext;
        this.f10692d = j10;
    }

    public final Object execute() {
        return this.f10689a.lambda$logAndUpdateState$4(this.f10690b, this.f10691c, this.f10692d);
    }
}
