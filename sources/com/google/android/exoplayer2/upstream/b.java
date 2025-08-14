package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.BandwidthMeter;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BandwidthMeter.EventListener.EventDispatcher.HandlerAndListener f17021a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17022b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f17023c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f17024d;

    public /* synthetic */ b(BandwidthMeter.EventListener.EventDispatcher.HandlerAndListener handlerAndListener, int i10, long j10, long j11) {
        this.f17021a = handlerAndListener;
        this.f17022b = i10;
        this.f17023c = j10;
        this.f17024d = j11;
    }

    public final void run() {
        this.f17021a.listener.onBandwidthSample(this.f17022b, this.f17023c, this.f17024d);
    }
}
