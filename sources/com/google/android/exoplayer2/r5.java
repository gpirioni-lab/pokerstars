package com.google.android.exoplayer2;

import com.google.android.exoplayer2.SimpleBasePlayer;

public final /* synthetic */ class r5 implements SimpleBasePlayer.PositionSupplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f16849a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ long f16850b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f16851c;

    public /* synthetic */ r5(long j10, long j11, float f10) {
        this.f16849a = j10;
        this.f16850b = j11;
        this.f16851c = f10;
    }

    public final long get() {
        return t5.d(this.f16849a, this.f16850b, this.f16851c);
    }
}
