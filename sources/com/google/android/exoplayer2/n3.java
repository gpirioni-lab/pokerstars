package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;
import java.util.List;

public final /* synthetic */ class n3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16784a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16785b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f16786c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16787d;

    public /* synthetic */ n3(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, List list, int i10) {
        this.f16784a = simpleBasePlayer;
        this.f16785b = state;
        this.f16786c = list;
        this.f16787d = i10;
    }

    public final Object get() {
        return this.f16784a.lambda$addMediaItems$3(this.f16785b, this.f16786c, this.f16787d);
    }
}
