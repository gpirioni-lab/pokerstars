package com.google.android.exoplayer2;

public final /* synthetic */ class x5 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ StreamVolumeManager f17101a;

    public /* synthetic */ x5(StreamVolumeManager streamVolumeManager) {
        this.f17101a = streamVolumeManager;
    }

    public final void run() {
        this.f17101a.updateVolumeAndNotifyIfChanged();
    }
}
