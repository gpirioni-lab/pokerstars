package com.google.android.exoplayer2;

import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.util.ListenerSet;

public final /* synthetic */ class p1 implements ListenerSet.Event {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16822a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f16823b;

    public /* synthetic */ p1(int i10, boolean z10) {
        this.f16822a = i10;
        this.f16823b = z10;
    }

    public final void invoke(Object obj) {
        ((Player.Listener) obj).onDeviceVolumeChanged(this.f16822a, this.f16823b);
    }
}
