package com.google.android.exoplayer2.source;

import com.google.common.base.Supplier;

public final /* synthetic */ class h implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f16902a;

    public /* synthetic */ h(Class cls) {
        this.f16902a = cls;
    }

    public final Object get() {
        return DefaultMediaSourceFactory.newInstance(this.f16902a);
    }
}
