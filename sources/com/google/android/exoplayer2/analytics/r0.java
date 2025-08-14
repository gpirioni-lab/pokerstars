package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class r0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsListener.EventTime f16553a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Player.Commands f16554b;

    public /* synthetic */ r0(AnalyticsListener.EventTime eventTime, Player.Commands commands) {
        this.f16553a = eventTime;
        this.f16554b = commands;
    }

    public final void invoke(Object obj) {
        ((AnalyticsListener) obj).onAvailableCommandsChanged(this.f16553a, this.f16554b);
    }
}
