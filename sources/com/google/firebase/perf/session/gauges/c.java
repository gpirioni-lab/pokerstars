package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.v1.ApplicationProcessState;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GaugeManager f17911a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17912b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f17913c;

    public /* synthetic */ c(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState) {
        this.f17911a = gaugeManager;
        this.f17912b = str;
        this.f17913c = applicationProcessState;
    }

    public final void run() {
        this.f17911a.lambda$stopCollectingGauges$3(this.f17912b, this.f17913c);
    }
}
