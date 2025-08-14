package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.NetworkTypeObserver;

public final /* synthetic */ class j implements NetworkTypeObserver.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultBandwidthMeter f17033a;

    public /* synthetic */ j(DefaultBandwidthMeter defaultBandwidthMeter) {
        this.f17033a = defaultBandwidthMeter;
    }

    public final void onNetworkTypeChanged(int i10) {
        this.f17033a.onNetworkTypeChanged(i10);
    }
}
