package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class r4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16848a;

    public /* synthetic */ r4(SimpleBasePlayer.State state) {
        this.f16848a = state;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onMetadata(this.f16848a.timedMetadata);
    }
}
