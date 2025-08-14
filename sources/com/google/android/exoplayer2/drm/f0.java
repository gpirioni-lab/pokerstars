package com.google.android.exoplayer2.drm;

import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class f0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f16646a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSession f16647b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f16648c;

    public /* synthetic */ f0(OfflineLicenseHelper offlineLicenseHelper, DrmSession drmSession, SettableFuture settableFuture) {
        this.f16646a = offlineLicenseHelper;
        this.f16647b = drmSession;
        this.f16648c = settableFuture;
    }

    public final void run() {
        this.f16646a.lambda$acquireFirstSessionOnHandlerThread$3(this.f16647b, this.f16648c);
    }
}
