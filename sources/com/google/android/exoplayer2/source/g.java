package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class g implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f16900a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataSource.Factory f16901b;

    public /* synthetic */ g(Class cls, DataSource.Factory factory) {
        this.f16900a = cls;
        this.f16901b = factory;
    }

    public final Object get() {
        return DefaultMediaSourceFactory.newInstance(this.f16900a, this.f16901b);
    }
}
