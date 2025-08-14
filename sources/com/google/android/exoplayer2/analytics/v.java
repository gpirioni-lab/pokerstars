package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class v implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16570a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16571b;

    public /* synthetic */ v(AnalyticsListener.EventTime eventTime, String str) {
        this.f16570a = eventTime;
        this.f16571b = str;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioDecoderReleased(this.f16570a, this.f16571b);
    }
}
