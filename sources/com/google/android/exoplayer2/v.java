package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.util.Clock;
import com.google.common.base.Function;

public final /* synthetic */ class v implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsCollector f17050a;

    public /* synthetic */ v(AnalyticsCollector analyticsCollector) {
        this.f17050a = analyticsCollector;
    }

    public final Object apply(Object obj) {
        return ExoPlayer.Builder.lambda$setAnalyticsCollector$21(this.f17050a, (Clock) obj);
    }
}
