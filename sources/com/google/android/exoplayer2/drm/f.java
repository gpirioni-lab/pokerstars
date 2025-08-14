package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;

public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultDrmSessionManager.PreacquiredSessionReference f16645a;

    public /* synthetic */ f(DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference) {
        this.f16645a = preacquiredSessionReference;
    }

    public final void run() {
        this.f16645a.lambda$release$1();
    }
}
