package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class l implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16507a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16508b;

    public /* synthetic */ l(AnalyticsListener.EventTime eventTime, long j10) {
        this.f16507a = eventTime;
        this.f16508b = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onSeekForwardIncrementChanged(this.f16507a, this.f16508b);
    }
}
