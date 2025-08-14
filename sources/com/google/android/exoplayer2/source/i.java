package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.common.base.Supplier;

public final /* synthetic */ class i implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DefaultMediaSourceFactory.DelegateFactoryLoader f16908a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DataSource.Factory f16909b;

    public /* synthetic */ i(DefaultMediaSourceFactory.DelegateFactoryLoader delegateFactoryLoader, DataSource.Factory factory) {
        this.f16908a = delegateFactoryLoader;
        this.f16909b = factory;
    }

    public final Object get() {
        return this.f16908a.lambda$maybeLoadSupplier$4(this.f16909b);
    }
}
