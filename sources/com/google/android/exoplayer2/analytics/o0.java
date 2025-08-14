package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class o0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16533b;

    public /* synthetic */ o0(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        this.f16532a = eventTime;
        this.f16533b = mediaLoadData;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onUpstreamDiscarded(this.f16532a, this.f16533b);
    }
}
