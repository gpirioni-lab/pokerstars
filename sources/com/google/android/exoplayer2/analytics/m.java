package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class m implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16514a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceInfo f16515b;

    public /* synthetic */ m(AnalyticsListener.EventTime eventTime, DeviceInfo deviceInfo) {
        this.f16514a = eventTime;
        this.f16515b = deviceInfo;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onDeviceInfoChanged(this.f16514a, this.f16515b);
    }
}
