package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class u implements ListenerSet.IterationFinishedEvent {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultAnalyticsCollector f16565a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Player f16566b;

    public /* synthetic */ u(DefaultAnalyticsCollector defaultAnalyticsCollector, Player player) {
        this.f16565a = defaultAnalyticsCollector;
        this.f16566b = player;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        this.f16565a.lambda$setPlayer$1(this.f16566b, (AnalyticsListener) obj, flagSet);
    }
}
