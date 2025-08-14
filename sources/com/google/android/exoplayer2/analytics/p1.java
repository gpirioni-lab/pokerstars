package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class p1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16542a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f16543b;

    public /* synthetic */ p1(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f16542a = eventTime;
        this.f16543b = exc;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoCodecError(this.f16542a, this.f16543b);
    }
}
