package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class v3 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f17056a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f17057b;

    public /* synthetic */ v3(SimpleBasePlayer.State state, int i10) {
        this.f17056a = state;
        this.f17057b = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onTimelineChanged(this.f17056a.timeline, this.f17057b);
    }
}
