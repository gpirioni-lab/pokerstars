package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class s implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16556a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LoadEventInfo f16557b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ MediaLoadData f16558c;

    public /* synthetic */ s(AnalyticsListener.EventTime eventTime, LoadEventInfo loadEventInfo, MediaLoadData mediaLoadData) {
        this.f16556a = eventTime;
        this.f16557b = loadEventInfo;
        this.f16558c = mediaLoadData;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onLoadCanceled(this.f16556a, this.f16557b, this.f16558c);
    }
}
