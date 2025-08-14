package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class w implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16574a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16575b;

    public /* synthetic */ w(AnalyticsListener.EventTime eventTime, long j10) {
        this.f16574a = eventTime;
        this.f16575b = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioPositionAdvancing(this.f16574a, this.f16575b);
    }
}
