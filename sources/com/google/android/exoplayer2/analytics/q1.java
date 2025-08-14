package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class q1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16548a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16549b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16550c;

    public /* synthetic */ q1(AnalyticsListener.EventTime eventTime, long j10, int i10) {
        this.f16548a = eventTime;
        this.f16549b = j10;
        this.f16550c = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onVideoFrameProcessingOffset(this.f16548a, this.f16549b, this.f16550c);
    }
}
