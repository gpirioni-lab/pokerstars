package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class k1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16506b;

    public /* synthetic */ k1(AnalyticsListener.EventTime eventTime, int i10) {
        this.f16505a = eventTime;
        this.f16506b = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onTimelineChanged(this.f16505a, this.f16506b);
    }
}
