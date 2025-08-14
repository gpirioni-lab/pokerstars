package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.common.base.Supplier;

public final /* synthetic */ class w implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TrackSelector f17090a;

    public /* synthetic */ w(TrackSelector trackSelector) {
        this.f17090a = trackSelector;
    }

    public final Object get() {
        return ExoPlayer.Builder.lambda$new$10(this.f17090a);
    }
}
