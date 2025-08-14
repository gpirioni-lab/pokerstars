package com.google.android.exoplayer2.upstream.experimental;

import com.google.android.exoplayer2.util.NetworkTypeObserver;

public final /* synthetic */ class a implements NetworkTypeObserver.Listener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExperimentalBandwidthMeter f17026a;

    public /* synthetic */ a(ExperimentalBandwidthMeter experimentalBandwidthMeter) {
        this.f17026a = experimentalBandwidthMeter;
    }

    public final void onNetworkTypeChanged(int i10) {
        this.f17026a.onNetworkTypeChanged(i10);
    }
}
