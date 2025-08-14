package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.video.VideoSize;

public final /* synthetic */ class z implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16587a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ VideoSize f16588b;

    public /* synthetic */ z(AnalyticsListener.EventTime eventTime, VideoSize videoSize) {
        this.f16587a = eventTime;
        this.f16588b = videoSize;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onVideoSizeChanged$56(this.f16587a, this.f16588b, (AnalyticsListener) obj);
    }
}
