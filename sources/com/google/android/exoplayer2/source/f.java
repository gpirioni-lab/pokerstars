package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class f implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f16898a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataSource.Factory f16899b;

    public /* synthetic */ f(Class cls, DataSource.Factory factory) {
        this.f16898a = cls;
        this.f16899b = factory;
    }

    public final Object get() {
        return DefaultMediaSourceFactory.newInstance(this.f16898a, this.f16899b);
    }
}
