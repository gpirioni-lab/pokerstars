package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DefaultDrmSessionManager;

public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultDrmSessionManager.PreacquiredSessionReference f16649a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Format f16650b;

    public /* synthetic */ g(DefaultDrmSessionManager.PreacquiredSessionReference preacquiredSessionReference, Format format) {
        this.f16649a = preacquiredSessionReference;
        this.f16650b = format;
    }

    public final void run() {
        this.f16649a.lambda$acquire$0(this.f16650b);
    }
}
