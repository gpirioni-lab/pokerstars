package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class f0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16469a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f16470b;

    public /* synthetic */ f0(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f16469a = eventTime;
        this.f16470b = exc;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioSinkError(this.f16469a, this.f16470b);
    }
}
