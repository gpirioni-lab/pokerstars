package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class o3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f16800b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ long f16801c;

    public /* synthetic */ o3(SimpleBasePlayer.State state, int i10, long j10) {
        this.f16799a = state;
        this.f16800b = i10;
        this.f16801c = j10;
    }

    public final Object get() {
        return SimpleBasePlayer.getStateWithNewPlaylistAndPosition(this.f16799a, this.f16799a.playlist, this.f16800b, this.f16801c);
    }
}
