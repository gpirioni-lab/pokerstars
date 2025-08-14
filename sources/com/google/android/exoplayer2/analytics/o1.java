package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class o1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16534a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaMetadata f16535b;

    public /* synthetic */ o1(AnalyticsListener.EventTime eventTime, MediaMetadata mediaMetadata) {
        this.f16534a = eventTime;
        this.f16535b = mediaMetadata;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onMediaMetadataChanged(this.f16534a, this.f16535b);
    }
}
