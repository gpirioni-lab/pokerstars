package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class h0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16482b;

    public /* synthetic */ h0(AnalyticsListener.EventTime eventTime, long j10) {
        this.f16481a = eventTime;
        this.f16482b = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onSeekBackIncrementChanged(this.f16481a, this.f16482b);
    }
}
