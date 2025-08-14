package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class l implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16662a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16663b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Exception f16664c;

    public /* synthetic */ l(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, Exception exc) {
        this.f16662a = eventDispatcher;
        this.f16663b = drmSessionEventListener;
        this.f16664c = exc;
    }

    public final void run() {
        this.f16662a.lambda$drmSessionManagerError$2(this.f16663b, this.f16664c);
    }
}
