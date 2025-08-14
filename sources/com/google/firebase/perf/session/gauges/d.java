package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.v1.ApplicationProcessState;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ GaugeManager f17914a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f17915b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f17916c;

    public /* synthetic */ d(GaugeManager gaugeManager, String str, ApplicationProcessState applicationProcessState) {
        this.f17914a = gaugeManager;
        this.f17915b = str;
        this.f17916c = applicationProcessState;
    }

    public final void run() {
        this.f17914a.lambda$startCollectingGauges$2(this.f17915b, this.f17916c);
    }
}
