package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class d implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16454a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f16455b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16456c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f16457d;

    public /* synthetic */ d(AnalyticsListener.EventTime eventTime, String str, long j10, long j11) {
        this.f16454a = eventTime;
        this.f16455b = str;
        this.f16456c = j10;
        this.f16457d = j11;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onVideoDecoderInitialized$14(this.f16454a, this.f16455b, this.f16456c, this.f16457d, (AnalyticsListener) obj);
    }
}
