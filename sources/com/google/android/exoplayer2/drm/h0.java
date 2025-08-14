package com.google.android.exoplayer2.drm;

import com.google.common.util.concurrent.SettableFuture;

public final /* synthetic */ class h0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OfflineLicenseHelper f16655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SettableFuture f16656b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DrmSession f16657c;

    public /* synthetic */ h0(OfflineLicenseHelper offlineLicenseHelper, SettableFuture settableFuture, DrmSession drmSession) {
        this.f16655a = offlineLicenseHelper;
        this.f16656b = settableFuture;
        this.f16657c = drmSession;
    }

    public final void run() {
        this.f16655a.lambda$getLicenseDurationRemainingSec$0(this.f16656b, this.f16657c);
    }
}
