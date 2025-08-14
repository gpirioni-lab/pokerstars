package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.Timeline;
import com.google.common.collect.ImmutableMap;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ServerSideAdInsertionMediaSource f16883a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ImmutableMap f16884b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Timeline f16885c;

    public /* synthetic */ i(ServerSideAdInsertionMediaSource serverSideAdInsertionMediaSource, ImmutableMap immutableMap, Timeline timeline) {
        this.f16883a = serverSideAdInsertionMediaSource;
        this.f16884b = immutableMap;
        this.f16885c = timeline;
    }

    public final void run() {
        this.f16883a.lambda$setAdPlaybackStates$0(this.f16884b, this.f16885c);
    }
}
