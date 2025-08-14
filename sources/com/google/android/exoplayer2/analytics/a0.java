package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class a0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16436a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Tracks f16437b;

    public /* synthetic */ a0(AnalyticsListener.EventTime eventTime, Tracks tracks) {
        this.f16436a = eventTime;
        this.f16437b = tracks;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onTracksChanged(this.f16436a, this.f16437b);
    }
}
