package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Util;

public final /* synthetic */ class v4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f17058a;

    public /* synthetic */ v4(SimpleBasePlayer.State state) {
        this.f17058a = state;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onPlayerError((PlaybackException) Util.castNonNull(this.f17058a.playerError));
    }
}
