package com.google.firebase.perf.transport;

import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.GaugeMetric;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransportManager f17931a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ GaugeMetric f17932b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f17933c;

    public /* synthetic */ g(TransportManager transportManager, GaugeMetric gaugeMetric, ApplicationProcessState applicationProcessState) {
        this.f17931a = transportManager;
        this.f17932b = gaugeMetric;
        this.f17933c = applicationProcessState;
    }

    public final void run() {
        this.f17931a.lambda$log$4(this.f17932b, this.f17933c);
    }
}
