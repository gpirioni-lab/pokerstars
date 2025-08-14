package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class g implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Uploader f10682a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10683b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f10684c;

    public /* synthetic */ g(Uploader uploader, TransportContext transportContext, int i10) {
        this.f10682a = uploader;
        this.f10683b = transportContext;
        this.f10684c = i10;
    }

    public final Object execute() {
        return this.f10682a.lambda$upload$0(this.f10683b, this.f10684c);
    }
}
