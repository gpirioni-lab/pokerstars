package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class e implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Class f16896a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataSource.Factory f16897b;

    public /* synthetic */ e(Class cls, DataSource.Factory factory) {
        this.f16896a = cls;
        this.f16897b = factory;
    }

    public final Object get() {
        return DefaultMediaSourceFactory.newInstance(this.f16896a, this.f16897b);
    }
}
