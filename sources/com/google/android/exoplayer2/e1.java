package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class e1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackInfo f16678a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16679b;

    public /* synthetic */ e1(PlaybackInfo playbackInfo, int i10) {
        this.f16678a = playbackInfo;
        this.f16679b = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onTimelineChanged(this.f16678a.timeline, this.f16679b);
    }
}
