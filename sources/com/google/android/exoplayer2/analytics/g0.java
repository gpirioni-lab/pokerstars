package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class g0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16474a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16475b;

    public /* synthetic */ g0(AnalyticsListener.EventTime eventTime, MediaLoadData mediaLoadData) {
        this.f16474a = eventTime;
        this.f16475b = mediaLoadData;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDownstreamFormatChanged(this.f16474a, this.f16475b);
    }
}
