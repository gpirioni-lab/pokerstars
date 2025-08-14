package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class e0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16463a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AudioAttributes f16464b;

    public /* synthetic */ e0(AnalyticsListener.EventTime eventTime, AudioAttributes audioAttributes) {
        this.f16463a = eventTime;
        this.f16464b = audioAttributes;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioAttributesChanged(this.f16463a, this.f16464b);
    }
}
