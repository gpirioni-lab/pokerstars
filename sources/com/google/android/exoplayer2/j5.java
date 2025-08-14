package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;
import java.util.List;

public final /* synthetic */ class j5 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16731a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f16732b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16733c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16734d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f16735e;

    public /* synthetic */ j5(SimpleBasePlayer simpleBasePlayer, List list, SimpleBasePlayer.State state, int i10, long j10) {
        this.f16731a = simpleBasePlayer;
        this.f16732b = list;
        this.f16733c = state;
        this.f16734d = i10;
        this.f16735e = j10;
    }

    public final Object get() {
        return this.f16731a.lambda$setMediaItemsInternal$2(this.f16732b, this.f16733c, this.f16734d, this.f16735e);
    }
}
