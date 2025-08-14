package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class n implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16522a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackException f16523b;

    public /* synthetic */ n(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        this.f16522a = eventTime;
        this.f16523b = playbackException;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlayerError(this.f16522a, this.f16523b);
    }
}
