package com.google.firebase.perf.session.gauges;

import com.google.firebase.perf.util.Timer;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MemoryGaugeCollector f17917a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Timer f17918b;

    public /* synthetic */ h(MemoryGaugeCollector memoryGaugeCollector, Timer timer) {
        this.f17917a = memoryGaugeCollector;
        this.f17918b = timer;
    }

    public final void run() {
        this.f17917a.lambda$scheduleMemoryMetricCollectionWithRate$0(this.f17918b);
    }
}
