package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class m1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16518a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16519b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16520c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16521d;

    public /* synthetic */ m1(AnalyticsListener.EventTime eventTime, int i10, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.f16518a = eventTime;
        this.f16519b = i10;
        this.f16520c = positionInfo;
        this.f16521d = positionInfo2;
    }

    public final void invoke(Object obj) {
        DefaultAnalyticsCollector.lambda$onPositionDiscontinuity$43(this.f16518a, this.f16519b, this.f16520c, this.f16521d, (AnalyticsListener) obj);
    }
}
