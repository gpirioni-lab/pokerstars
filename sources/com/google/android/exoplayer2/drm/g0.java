package com.google.android.exoplayer2.drm;

import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class g0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f16651a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f16652b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DrmSession f16653c;

    public /* synthetic */ g0(OfflineLicenseHelper offlineLicenseHelper, SettableFuture settableFuture, DrmSession drmSession) {
        this.f16651a = offlineLicenseHelper;
        this.f16652b = settableFuture;
        this.f16653c = drmSession;
    }

    public final void run() {
        this.f16651a.lambda$acquireSessionAndGetOfflineLicenseKeySetIdOnHandlerThread$1(this.f16652b, this.f16653c);
    }
}
