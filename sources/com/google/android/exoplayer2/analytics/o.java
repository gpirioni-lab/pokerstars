package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class o implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16530a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16531b;

    public /* synthetic */ o(AnalyticsListener.EventTime eventTime, boolean z10) {
        this.f16530a = eventTime;
        this.f16531b = z10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onSkipSilenceEnabledChanged(this.f16530a, this.f16531b);
    }
}
