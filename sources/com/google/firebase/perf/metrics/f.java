package com.google.firebase.perf.metrics;

import com.google.firebase.perf.v1.TraceMetric;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppStartTrace f17902a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TraceMetric.Builder f17903b;

    public /* synthetic */ f(AppStartTrace appStartTrace, TraceMetric.Builder builder) {
        this.f17902a = appStartTrace;
        this.f17903b = builder;
    }

    public final void run() {
        this.f17902a.lambda$logExperimentTrace$0(this.f17903b);
    }
}
