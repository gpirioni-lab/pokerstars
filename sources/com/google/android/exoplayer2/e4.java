package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class e4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16680a;

    public /* synthetic */ e4(SimpleBasePlayer.State state) {
        this.f16680a = state;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onSeekBackIncrementChanged(this.f16680a.seekBackIncrementMs);
    }
}
