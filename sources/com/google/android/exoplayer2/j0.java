package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class j0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaItem f16720a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16721b;

    public /* synthetic */ j0(MediaItem mediaItem, int i10) {
        this.f16720a = mediaItem;
        this.f16721b = i10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onMediaItemTransition(this.f16720a, this.f16721b);
    }
}
