package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class x4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Tracks f17100a;

    public /* synthetic */ x4(Tracks tracks) {
        this.f17100a = tracks;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onTracksChanged(this.f17100a);
    }
}
