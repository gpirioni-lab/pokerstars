package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.common.base.Supplier;

public final /* synthetic */ class j implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackSelector f16719a;

    public /* synthetic */ j(TrackSelector trackSelector) {
        this.f16719a = trackSelector;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$setTrackSelector$18(this.f16719a);
    }
}
