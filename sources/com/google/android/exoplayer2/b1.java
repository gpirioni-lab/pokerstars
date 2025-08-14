package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class b1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl f16621a;

    public /* synthetic */ b1(ExoPlayerImpl exoPlayerImpl) {
        this.f16621a = exoPlayerImpl;
    }

    public final void invoke(Object obj) {
        this.f16621a.lambda$updateAvailableCommands$26((Player.Listener) obj);
    }
}
