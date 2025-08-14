package com.google.firebase.perf.transport;

import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.TraceMetric;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransportManager f17921a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TraceMetric f17922b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f17923c;

    public /* synthetic */ b(TransportManager transportManager, TraceMetric traceMetric, ApplicationProcessState applicationProcessState) {
        this.f17921a = transportManager;
        this.f17922b = traceMetric;
        this.f17923c = applicationProcessState;
    }

    public final void run() {
        this.f17921a.lambda$log$2(this.f17922b, this.f17923c);
    }
}
