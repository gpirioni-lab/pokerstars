package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayerImplInternal;

public final /* synthetic */ class s0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl f16853a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImplInternal.PlaybackInfoUpdate f16854b;

    public /* synthetic */ s0(ExoPlayerImpl exoPlayerImpl, ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f16853a = exoPlayerImpl;
        this.f16854b = playbackInfoUpdate;
    }

    public final void run() {
        this.f16853a.lambda$new$1(this.f16854b);
    }
}
