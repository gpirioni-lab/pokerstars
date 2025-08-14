package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CpuGaugeCollector f17907a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Timer f17908b;

    public /* synthetic */ a(CpuGaugeCollector cpuGaugeCollector, Timer timer) {
        this.f17907a = cpuGaugeCollector;
        this.f17908b = timer;
    }

    public final void run() {
        this.f17907a.lambda$scheduleCpuMetricCollectionWithRate$0(this.f17908b);
    }
}
