package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class v0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl f17051a;

    public /* synthetic */ v0(ExoPlayerImpl exoPlayerImpl) {
        this.f17051a = exoPlayerImpl;
    }

    public final void invoke(Object obj) {
        this.f17051a.lambda$setPlaylistMetadata$7((Player.Listener) obj);
    }
}
