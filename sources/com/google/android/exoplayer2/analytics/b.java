package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class b implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16440a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Metadata f16441b;

    public /* synthetic */ b(AnalyticsListener.EventTime eventTime, Metadata metadata) {
        this.f16440a = eventTime;
        this.f16441b = metadata;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onMetadata(this.f16440a, this.f16441b);
    }
}
