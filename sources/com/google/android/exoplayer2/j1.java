package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class j1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16722a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16723b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Player.PositionInfo f16724c;

    public /* synthetic */ j1(int i10, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2) {
        this.f16722a = i10;
        this.f16723b = positionInfo;
        this.f16724c = positionInfo2;
    }

    public final void invoke(Object obj) {
        ExoPlayerImpl.lambda$updatePlaybackInfo$13(this.f16722a, this.f16723b, this.f16724c, (Player.Listener) obj);
    }
}
