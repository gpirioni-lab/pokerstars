package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class r implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16551a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16552b;

    public /* synthetic */ r(AnalyticsListener.EventTime eventTime, long j10) {
        this.f16551a = eventTime;
        this.f16552b = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onMaxSeekToPreviousPositionChanged(this.f16551a, this.f16552b);
    }
}
