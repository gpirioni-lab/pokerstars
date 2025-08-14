package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16660a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16661b;

    public /* synthetic */ k(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener) {
        this.f16660a = eventDispatcher;
        this.f16661b = drmSessionEventListener;
    }

    public final void run() {
        this.f16660a.lambda$drmSessionReleased$5(this.f16661b);
    }
}
