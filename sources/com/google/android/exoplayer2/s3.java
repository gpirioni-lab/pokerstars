package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;
import com.google.android.exoplayer2.util.Size;
import com.google.common.base.Supplier;

public final /* synthetic */ class s3 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SimpleBasePlayer.State f16858a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Size f16859b;

    public /* synthetic */ s3(SimpleBasePlayer.State state, Size size) {
        this.f16858a = state;
        this.f16859b = size;
    }

    public final Object get() {
        return this.f16858a.buildUpon().setSurfaceSize(this.f16859b).build();
    }
}
