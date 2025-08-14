package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class i0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16488a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16489b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16490c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16491d;

    public /* synthetic */ i0(AnalyticsListener.EventTime eventTime, int i10, long j10, long j11) {
        this.f16488a = eventTime;
        this.f16489b = i10;
        this.f16490c = j10;
        this.f16491d = j11;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAudioUnderrun(this.f16488a, this.f16489b, this.f16490c, this.f16491d);
    }
}
