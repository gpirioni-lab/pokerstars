package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.FlagSet;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class d5 implements ListenerSet.IterationFinishedEvent {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16635a;

    public /* synthetic */ d5(SimpleBasePlayer simpleBasePlayer) {
        this.f16635a = simpleBasePlayer;
    }

    public final void invoke(Object obj, FlagSet flagSet) {
        this.f16635a.lambda$new$0((Player.Listener) obj, flagSet);
    }
}
