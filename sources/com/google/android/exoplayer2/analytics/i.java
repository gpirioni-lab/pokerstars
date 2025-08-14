package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class i implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16485a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f16486b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16487c;

    public /* synthetic */ i(AnalyticsListener.EventTime eventTime, Object obj, long j10) {
        this.f16485a = eventTime;
        this.f16486b = obj;
        this.f16487c = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onRenderedFirstFrame(this.f16485a, this.f16486b, this.f16487c);
    }
}
