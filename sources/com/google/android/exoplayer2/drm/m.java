package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.drm.DrmSessionEventListener;

public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener.EventDispatcher f16665a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DrmSessionEventListener f16666b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16667c;

    public /* synthetic */ m(DrmSessionEventListener.EventDispatcher eventDispatcher, DrmSessionEventListener drmSessionEventListener, int i10) {
        this.f16665a = eventDispatcher;
        this.f16666b = drmSessionEventListener;
        this.f16667c = i10;
    }

    public final void run() {
        this.f16665a.lambda$drmSessionAcquired$0(this.f16666b, this.f16667c);
    }
}
