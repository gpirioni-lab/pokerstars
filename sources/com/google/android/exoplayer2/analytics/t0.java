package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class t0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16563a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f16564b;

    public /* synthetic */ t0(AnalyticsListener.EventTime eventTime, float f10) {
        this.f16563a = eventTime;
        this.f16564b = f10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVolumeChanged(this.f16563a, this.f16564b);
    }
}
