package com.google.firebase.perf.transport;

import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.NetworkRequestMetric;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TransportManager f17925a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NetworkRequestMetric f17926b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ApplicationProcessState f17927c;

    public /* synthetic */ d(TransportManager transportManager, NetworkRequestMetric networkRequestMetric, ApplicationProcessState applicationProcessState) {
        this.f17925a = transportManager;
        this.f17926b = networkRequestMetric;
        this.f17927c = applicationProcessState;
    }

    public final void run() {
        this.f17925a.lambda$log$3(this.f17926b, this.f17927c);
    }
}
