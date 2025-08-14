package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class e implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackException f16462b;

    public /* synthetic */ e(AnalyticsListener.EventTime eventTime, PlaybackException playbackException) {
        this.f16461a = eventTime;
        this.f16462b = playbackException;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlayerErrorChanged(this.f16461a, this.f16462b);
    }
}
