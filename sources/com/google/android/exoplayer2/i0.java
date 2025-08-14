package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class i0 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16713a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16714b;

    public /* synthetic */ i0(int i10, int i11) {
        this.f16713a = i10;
        this.f16714b = i11;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onSurfaceSizeChanged(this.f16713a, this.f16714b);
    }
}
