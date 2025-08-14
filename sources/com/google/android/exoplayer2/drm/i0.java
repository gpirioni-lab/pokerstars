package com.google.android.exoplayer2.drm;

import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class i0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f16658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f16659b;

    public /* synthetic */ i0(OfflineLicenseHelper offlineLicenseHelper, SettableFuture settableFuture) {
        this.f16658a = offlineLicenseHelper;
        this.f16659b = settableFuture;
    }

    public final void run() {
        this.f16658a.lambda$releaseManagerOnHandlerThread$4(this.f16659b);
    }
}
