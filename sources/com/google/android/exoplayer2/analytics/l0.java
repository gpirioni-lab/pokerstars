package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class l0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16509a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16510b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16511c;

    public /* synthetic */ l0(AnalyticsListener.EventTime eventTime, int i10, long j10) {
        this.f16509a = eventTime;
        this.f16510b = i10;
        this.f16511c = j10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDroppedVideoFrames(this.f16509a, this.f16510b, this.f16511c);
    }
}
