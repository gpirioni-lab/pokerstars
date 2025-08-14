package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class h4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16707b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16708c;

    public /* synthetic */ h4(int i10, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.f16706a = i10;
        this.f16707b = positionInfo;
        this.f16708c = positionInfo2;
    }

    public final void invoke(Object obj) {
        SimpleBasePlayer.lambda$updateStateAndInformListeners$32(this.f16706a, this.f16707b, this.f16708c, (Player.Listener) obj);
    }
}
