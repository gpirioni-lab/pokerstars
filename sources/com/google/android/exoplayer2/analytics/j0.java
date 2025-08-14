package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class j0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16497a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16498b;

    public /* synthetic */ j0(AnalyticsListener.EventTime eventTime, int i10) {
        this.f16497a = eventTime;
        this.f16498b = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlaybackSuppressionReasonChanged(this.f16497a, this.f16498b);
    }
}
