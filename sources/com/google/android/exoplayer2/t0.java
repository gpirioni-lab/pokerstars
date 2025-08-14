package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class t0 implements ListenerSet.IterationFinishedEvent {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ExoPlayerImpl f16955a;

    public /* synthetic */ t0(ExoPlayerImpl exoPlayerImpl) {
        this.f16955a = exoPlayerImpl;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        this.f16955a.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
