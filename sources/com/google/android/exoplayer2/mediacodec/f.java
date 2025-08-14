package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.mediacodec.AsynchronousMediaCodecAdapter;
import com.google.common.base.Supplier;

public final /* synthetic */ class f implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f16771a;

    public /* synthetic */ f(int i10) {
        this.f16771a = i10;
    }

    public final Object get() {
        return AsynchronousMediaCodecAdapter.Factory.lambda$new$1(this.f16771a);
    }
}
