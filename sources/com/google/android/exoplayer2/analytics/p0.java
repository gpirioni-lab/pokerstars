package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class p0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16541b;

    public /* synthetic */ p0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f16540a = eventTime;
        this.f16541b = decoderCounters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioEnabled(this.f16540a, this.f16541b);
    }
}
