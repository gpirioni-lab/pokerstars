package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class p implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16536a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16537b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16538c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16539d;

    public /* synthetic */ p(AnalyticsListener.EventTime eventTime, String str, long j10, long j11) {
        this.f16536a = eventTime;
        this.f16537b = str;
        this.f16538c = j10;
        this.f16539d = j11;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onAudioDecoderInitialized$4(this.f16536a, this.f16537b, this.f16538c, this.f16539d, (AnalyticsListener) obj);
    }
}
