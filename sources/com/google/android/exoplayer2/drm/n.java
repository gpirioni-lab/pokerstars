package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class n implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16668a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16669b;

    public /* synthetic */ n(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener) {
        this.f16668a = eventDispatcher;
        this.f16669b = drmSessionEventListener;
    }

    public final void run() {
        this.f16668a.lambda$drmKeysRemoved$4(this.f16669b);
    }
}
