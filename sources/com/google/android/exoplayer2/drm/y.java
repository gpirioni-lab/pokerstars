package com.google.android.exoplayer2.drm;

import android.media.MediaDrm;
import android.media.MediaDrm$OnExpirationUpdateListener;
import com.google.android.exoplayer2.drm.ExoMediaDrm;

public final /* synthetic */ class y implements MediaDrm$OnExpirationUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FrameworkMediaDrm f16674a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExoMediaDrm.OnExpirationUpdateListener f16675b;

    public /* synthetic */ y(FrameworkMediaDrm frameworkMediaDrm, ExoMediaDrm.OnExpirationUpdateListener onExpirationUpdateListener) {
        this.f16674a = frameworkMediaDrm;
        this.f16675b = onExpirationUpdateListener;
    }

    public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j10) {
        this.f16674a.lambda$setOnExpirationUpdateListener$3(this.f16675b, mediaDrm, bArr, j10);
    }
}
