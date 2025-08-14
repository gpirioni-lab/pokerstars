package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class f4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16691a;

    public /* synthetic */ f4(SimpleBasePlayer.State state) {
        this.f16691a = state;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onSeekForwardIncrementChanged(this.f16691a.seekForwardIncrementMs);
    }
}
