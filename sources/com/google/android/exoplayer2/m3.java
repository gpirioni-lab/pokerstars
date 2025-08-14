package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.common.base.Supplier;
import java.util.List;

public final /* synthetic */ class m3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer f16760a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16761b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f16762c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f16763d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f16764e;

    public /* synthetic */ m3(SimpleBasePlayer simpleBasePlayer, SimpleBasePlayer.State state, List list, int i10, int i11) {
        this.f16760a = simpleBasePlayer;
        this.f16761b = state;
        this.f16762c = list;
        this.f16763d = i10;
        this.f16764e = i11;
    }

    public final Object get() {
        return this.f16760a.lambda$replaceMediaItems$5(this.f16761b, this.f16762c, this.f16763d, this.f16764e);
    }
}
