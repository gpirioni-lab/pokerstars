package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class n1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16527a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16528b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16529c;

    public /* synthetic */ n1(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16527a = eventTime;
        this.f16528b = loadEventInfo;
        this.f16529c = mediaLoadData;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadCompleted(this.f16527a, this.f16528b, this.f16529c);
    }
}
