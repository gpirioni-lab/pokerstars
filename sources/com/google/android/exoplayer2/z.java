package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.util.Clock;
import com.google.common.base.Function;

public final /* synthetic */ class z implements Function {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AnalyticsCollector f17106a;

    public /* synthetic */ z(AnalyticsCollector analyticsCollector) {
        this.f17106a = analyticsCollector;
    }

    public final Object apply(Object obj) {
        return ExoPlayer.Builder.lambda$new$13(this.f17106a, (Clock) obj);
    }
}
