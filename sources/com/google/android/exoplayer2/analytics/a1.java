package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class a1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16438a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16439b;

    public /* synthetic */ a1(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f16438a = eventTime;
        this.f16439b = decoderCounters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioDisabled(this.f16438a, this.f16439b);
    }
}
