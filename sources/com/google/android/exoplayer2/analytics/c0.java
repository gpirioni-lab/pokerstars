package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class c0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16449a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16450b;

    public /* synthetic */ c0(AnalyticsListener.EventTime eventTime, boolean z10) {
        this.f16449a = eventTime;
        this.f16450b = z10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onIsPlayingChanged(this.f16449a, this.f16450b);
    }
}
