package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class w0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CueGroup f16577b;

    public /* synthetic */ w0(AnalyticsListener.EventTime eventTime, CueGroup cueGroup) {
        this.f16576a = eventTime;
        this.f16577b = cueGroup;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onCues(this.f16576a, this.f16577b);
    }
}
