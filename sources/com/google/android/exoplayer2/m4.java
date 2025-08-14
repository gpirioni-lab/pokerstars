package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class m4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16765a;

    public /* synthetic */ m4(SimpleBasePlayer.State state) {
        this.f16765a = state;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onSurfaceSizeChanged(this.f16765a.surfaceSize.getWidth(), this.f16765a.surfaceSize.getHeight());
    }
}
