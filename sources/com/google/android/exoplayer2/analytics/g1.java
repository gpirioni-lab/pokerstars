package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class g1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16476a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16477b;

    public /* synthetic */ g1(AnalyticsListener.EventTime eventTime, boolean z10) {
        this.f16476a = eventTime;
        this.f16477b = z10;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onIsLoadingChanged$32(this.f16476a, this.f16477b, (AnalyticsListener) obj);
    }
}
