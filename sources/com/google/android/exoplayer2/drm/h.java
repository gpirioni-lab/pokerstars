package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultDrmSession f16654a;

    public /* synthetic */ h(DefaultDrmSession defaultDrmSession) {
        this.f16654a = defaultDrmSession;
    }

    public final void run() {
        this.f16654a.release((DrmSessionEventListener.EventDispatcher) null);
    }
}
