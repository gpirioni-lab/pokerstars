package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16672a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16673b;

    public /* synthetic */ p(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener) {
        this.f16672a = eventDispatcher;
        this.f16673b = drmSessionEventListener;
    }

    public final void run() {
        this.f16672a.lambda$drmKeysRestored$3(this.f16673b);
    }
}
