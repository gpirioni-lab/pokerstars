package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class j implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16496b;

    public /* synthetic */ j(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f16495a = eventTime;
        this.f16496b = decoderCounters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoEnabled(this.f16495a, this.f16496b);
    }
}
