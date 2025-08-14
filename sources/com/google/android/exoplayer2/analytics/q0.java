package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class q0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16546a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16547b;

    public /* synthetic */ q0(AnalyticsListener.EventTime eventTime, int i10) {
        this.f16546a = eventTime;
        this.f16547b = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onRepeatModeChanged(this.f16546a, this.f16547b);
    }
}
