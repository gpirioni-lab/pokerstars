package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class f implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16467a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16468b;

    public /* synthetic */ f(AnalyticsListener.EventTime eventTime, String str) {
        this.f16467a = eventTime;
        this.f16468b = str;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoDecoderReleased(this.f16467a, this.f16468b);
    }
}
