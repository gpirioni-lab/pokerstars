package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class h5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16709a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16710b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16711c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16712d;

    public /* synthetic */ h5(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, int i10, int i11) {
        this.f16709a = simpleBasePlayer;
        this.f16710b = state;
        this.f16711c = i10;
        this.f16712d = i11;
    }

    public final Object get() {
        return this.f16709a.lambda$removeMediaItems$6(this.f16710b, this.f16711c, this.f16712d);
    }
}
