package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16670a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16671b;

    public /* synthetic */ o(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener) {
        this.f16670a = eventDispatcher;
        this.f16671b = drmSessionEventListener;
    }

    public final void run() {
        this.f16670a.lambda$drmKeysLoaded$1(this.f16671b);
    }
}
