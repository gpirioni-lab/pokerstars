package com.google.android.exoplayer2.scheduler;

import com.google.android.exoplayer2.scheduler.RequirementsWatcher;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f16863a;

    public /* synthetic */ b(RequirementsWatcher.NetworkCallback networkCallback) {
        this.f16863a = networkCallback;
    }

    public final void run() {
        this.f16863a.lambda$postRecheckNotMetNetworkRequirements$1();
    }
}
