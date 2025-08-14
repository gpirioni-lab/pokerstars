package com.pokerstars.mpbba.api;

import com.pokerstars.mpbba.impl.StyleManagerImpl;

public final /* synthetic */ class k implements StyleManagerImpl.StyleManagerRunnableInterface {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Transformer f31972a;

    public /* synthetic */ k(Transformer transformer) {
        this.f31972a = transformer;
    }

    public final void run(StyleManagerImpl styleManagerImpl) {
        styleManagerImpl.addTransformer(this.f31972a);
    }
}
