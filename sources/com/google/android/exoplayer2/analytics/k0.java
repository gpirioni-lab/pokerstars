package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class k0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16502a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16503b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16504c;

    public /* synthetic */ k0(AnalyticsListener.EventTime eventTime, boolean z10, int i10) {
        this.f16502a = eventTime;
        this.f16503b = z10;
        this.f16504c = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlayerStateChanged(this.f16502a, this.f16503b, this.f16504c);
    }
}
