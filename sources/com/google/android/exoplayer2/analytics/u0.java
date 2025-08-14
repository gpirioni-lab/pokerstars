package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class u0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16567a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16568b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16569c;

    public /* synthetic */ u0(AnalyticsListener.EventTime eventTime, boolean z10, int i10) {
        this.f16567a = eventTime;
        this.f16568b = z10;
        this.f16569c = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onPlayWhenReadyChanged(this.f16567a, this.f16568b, this.f16569c);
    }
}
