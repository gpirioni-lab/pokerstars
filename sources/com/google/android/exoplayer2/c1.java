package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayerImplInternal;

public final /* synthetic */ class c1 implements ExoPlayerImplInternal.PlaybackInfoUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl f16625a;

    public /* synthetic */ c1(ExoPlayerImpl exoPlayerImpl) {
        this.f16625a = exoPlayerImpl;
    }

    public final void onPlaybackInfoUpdate(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f16625a.lambda$new$2(playbackInfoUpdate);
    }
}
