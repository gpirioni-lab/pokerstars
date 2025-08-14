package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class b1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16443a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16444b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16445c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16446d;

    public /* synthetic */ b1(AnalyticsListener.EventTime eventTime, int i10, long j10, long j11) {
        this.f16443a = eventTime;
        this.f16444b = i10;
        this.f16445c = j10;
        this.f16446d = j11;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onBandwidthEstimate(this.f16443a, this.f16444b, this.f16445c, this.f16446d);
    }
}
