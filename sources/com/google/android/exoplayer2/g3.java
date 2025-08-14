package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;

public final /* synthetic */ class g3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16694a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16695b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f16696c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16697d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f16698e;

    public /* synthetic */ g3(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, int i10, int i11, int i12) {
        this.f16694a = simpleBasePlayer;
        this.f16695b = state;
        this.f16696c = i10;
        this.f16697d = i11;
        this.f16698e = i12;
    }

    public final Object get() {
        return this.f16694a.lambda$moveMediaItems$4(this.f16695b, this.f16696c, this.f16697d, this.f16698e);
    }
}
