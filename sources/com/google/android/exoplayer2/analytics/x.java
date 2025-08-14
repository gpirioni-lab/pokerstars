package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class x implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16578a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaItem f16579b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16580c;

    public /* synthetic */ x(AnalyticsListener.EventTime eventTime, MediaItem mediaItem, int i10) {
        this.f16578a = eventTime;
        this.f16579b = mediaItem;
        this.f16580c = i10;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onMediaItemTransition(this.f16578a, this.f16579b, this.f16580c);
    }
}
