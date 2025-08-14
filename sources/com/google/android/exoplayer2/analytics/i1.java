package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class i1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16492a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16493b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16494c;

    public /* synthetic */ i1(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16492a = eventTime;
        this.f16493b = loadEventInfo;
        this.f16494c = mediaLoadData;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadStarted(this.f16492a, this.f16493b, this.f16494c);
    }
}
