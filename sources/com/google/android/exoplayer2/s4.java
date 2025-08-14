package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class s4 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaItem f16860a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16861b;

    public /* synthetic */ s4(MediaItem mediaItem, int i10) {
        this.f16860a = mediaItem;
        this.f16861b = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onMediaItemTransition(this.f16860a, this.f16861b);
    }
}
