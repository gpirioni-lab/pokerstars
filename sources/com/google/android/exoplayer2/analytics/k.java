package com.google.android.exoplayer2.analytics;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultAnalyticsCollector f16501a;

    public /* synthetic */ k(DefaultAnalyticsCollector defaultAnalyticsCollector) {
        this.f16501a = defaultAnalyticsCollector;
    }

    public final void run() {
        this.f16501a.releaseInternal();
    }
}
