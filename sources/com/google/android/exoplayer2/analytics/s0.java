package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class s0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16559a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16560b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16561c;

    public /* synthetic */ s0(AnalyticsListener.EventTime eventTime, int i10, int i11) {
        this.f16559a = eventTime;
        this.f16560b = i10;
        this.f16561c = i11;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onSurfaceSizeChanged(this.f16559a, this.f16560b, this.f16561c);
    }
}
