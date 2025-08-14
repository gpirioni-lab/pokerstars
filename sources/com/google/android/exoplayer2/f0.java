package com.google.android.exoplayer2;

import android.content.Context;
import com.google.android.exoplayer2.upstream.DefaultBandwidthMeter;
import com.google.common.base.Supplier;

public final /* synthetic */ class f0 implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f16688a;

    public /* synthetic */ f0(Context context) {
        this.f16688a = context;
    }

    public final Object get() {
        return DefaultBandwidthMeter.getSingletonInstance(this.f16688a);
    }
}
