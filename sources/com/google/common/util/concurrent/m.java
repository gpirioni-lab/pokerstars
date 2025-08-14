package com.google.common.util.concurrent;

import com.google.common.base.Supplier;

public final /* synthetic */ class m implements Supplier {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f17720a;

    public /* synthetic */ m(int i10) {
        this.f17720a = i10;
    }

    public final Object get() {
        return Striped.lambda$lazyWeakSemaphore$2(this.f17720a);
    }
}
