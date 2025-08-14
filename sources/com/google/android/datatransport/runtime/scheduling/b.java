package com.google.android.datatransport.runtime.scheduling;

import com.google.android.datatransport.TransportScheduleCallback;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultScheduler f10667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TransportContext f10668b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TransportScheduleCallback f10669c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ EventInternal f10670d;

    public /* synthetic */ b(DefaultScheduler defaultScheduler, TransportContext transportContext, TransportScheduleCallback transportScheduleCallback, EventInternal eventInternal) {
        this.f10667a = defaultScheduler;
        this.f10668b = transportContext;
        this.f10669c = transportScheduleCallback;
        this.f10670d = eventInternal;
    }

    public final void run() {
        this.f10667a.lambda$schedule$1(this.f10668b, this.f10669c, this.f10670d);
    }
}
