package com.google.android.exoplayer2.scheduler;

import com.google.android.exoplayer2.scheduler.RequirementsWatcher;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RequirementsWatcher.NetworkCallback f16864a;

    public /* synthetic */ c(RequirementsWatcher.NetworkCallback networkCallback) {
        this.f16864a = networkCallback;
    }

    public final void run() {
        this.f16864a.lambda$postCheckRequirements$0();
    }
}
