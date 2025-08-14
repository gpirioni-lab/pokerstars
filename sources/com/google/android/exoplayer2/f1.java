package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class f1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PlaybackInfo f16689a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16690b;

    public /* synthetic */ f1(PlaybackInfo playbackInfo, int i10) {
        this.f16689a = playbackInfo;
        this.f16690b = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onPlayWhenReadyChanged(this.f16689a.playWhenReady, this.f16690b);
    }
}
