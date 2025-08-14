package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class h implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16478a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16479b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f16480c;

    public /* synthetic */ h(AnalyticsListener.EventTime eventTime, int i10, boolean z10) {
        this.f16478a = eventTime;
        this.f16479b = i10;
        this.f16480c = z10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDeviceVolumeChanged(this.f16478a, this.f16479b, this.f16480c);
    }
}
