package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CpuGaugeCollector f17909a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Timer f17910b;

    public /* synthetic */ b(CpuGaugeCollector cpuGaugeCollector, Timer timer) {
        this.f17909a = cpuGaugeCollector;
        this.f17910b = timer;
    }

    public final void run() {
        this.f17909a.lambda$scheduleCpuMetricCollectionOnce$1(this.f17910b);
    }
}
