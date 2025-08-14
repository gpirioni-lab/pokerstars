package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class m0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DecoderCounters f16517b;

    public /* synthetic */ m0(AnalyticsListener.EventTime eventTime, DecoderCounters decoderCounters) {
        this.f16516a = eventTime;
        this.f16517b = decoderCounters;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoDisabled(this.f16516a, this.f16517b);
    }
}
