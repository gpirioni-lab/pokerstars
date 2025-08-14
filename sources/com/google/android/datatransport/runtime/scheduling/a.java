package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class a implements SynchronizationGuard.CriticalSection {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultScheduler f10664a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10665b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EventInternal f10666c;

    public /* synthetic */ a(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        this.f10664a = defaultScheduler;
        this.f10665b = transportContext;
        this.f10666c = eventInternal;
    }

    public final Object execute() {
        return this.f10664a.lambda$schedule$0(this.f10665b, this.f10666c);
    }
}
