package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class m5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16766a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MediaMetadata f16767b;

    public /* synthetic */ m5(SimpleBasePlayer.State state, MediaMetadata mediaMetadata) {
        this.f16766a = state;
        this.f16767b = mediaMetadata;
    }

    public final Object get() {
        return this.f16766a.buildUpon().setPlaylistMetadata(this.f16767b).build();
    }
}
