package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class q implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16545b;

    public /* synthetic */ q(AnalyticsListener.EventTime eventTime, int i10) {
        this.f16544a = eventTime;
        this.f16545b = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioSessionIdChanged(this.f16544a, this.f16545b);
    }
}
