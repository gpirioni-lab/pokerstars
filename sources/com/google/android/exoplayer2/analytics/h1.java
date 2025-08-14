package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class h1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16483a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PlaybackParameters f16484b;

    public /* synthetic */ h1(AnalyticsListener.EventTime eventTime, PlaybackParameters playbackParameters) {
        this.f16483a = eventTime;
        this.f16484b = playbackParameters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlaybackParametersChanged(this.f16483a, this.f16484b);
    }
}
