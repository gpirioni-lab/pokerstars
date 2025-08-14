package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemoryGaugeCollector f17919a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Timer f17920b;

    public /* synthetic */ i(MemoryGaugeCollector memoryGaugeCollector, Timer timer) {
        this.f17919a = memoryGaugeCollector;
        this.f17920b = timer;
    }

    public final void run() {
        this.f17919a.lambda$scheduleMemoryMetricCollectionOnce$1(this.f17920b);
    }
}
