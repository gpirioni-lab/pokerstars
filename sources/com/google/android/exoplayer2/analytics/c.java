package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class c implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16447a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TrackSelectionParameters f16448b;

    public /* synthetic */ c(AnalyticsListener.EventTime eventTime, TrackSelectionParameters trackSelectionParameters) {
        this.f16447a = eventTime;
        this.f16448b = trackSelectionParameters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onTrackSelectionParametersChanged(this.f16447a, this.f16448b);
    }
}
