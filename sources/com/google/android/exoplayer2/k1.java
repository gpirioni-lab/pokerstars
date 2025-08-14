package com.google.android.exoplayer2;

import com.google.android.exoplayer2.ExoPlayerImpl;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class k1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl.ComponentListener f16738a;

    public /* synthetic */ k1(ExoPlayerImpl.ComponentListener componentListener) {
        this.f16738a = componentListener;
    }

    public final void invoke(Object obj) {
        this.f16738a.lambda$onMetadata$4((Player.Listener) obj);
    }
}
