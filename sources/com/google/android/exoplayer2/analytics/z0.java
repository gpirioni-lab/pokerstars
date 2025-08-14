package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class z0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16589a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Exception f16590b;

    public /* synthetic */ z0(AnalyticsListener.EventTime eventTime, Exception exc) {
        this.f16589a = eventTime;
        this.f16590b = exc;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioCodecError(this.f16589a, this.f16590b);
    }
}
