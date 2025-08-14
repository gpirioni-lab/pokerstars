package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class d1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16459a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16460b;

    public /* synthetic */ d1(AnalyticsListener.EventTime eventTime, int i10) {
        this.f16459a = eventTime;
        this.f16460b = i10;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onDrmSessionAcquired$61(this.f16459a, this.f16460b, (AnalyticsListener) obj);
    }
}
