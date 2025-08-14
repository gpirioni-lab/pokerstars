package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class u0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16979a;

    public /* synthetic */ u0(int i10) {
        this.f16979a = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onAudioSessionIdChanged(this.f16979a);
    }
}
