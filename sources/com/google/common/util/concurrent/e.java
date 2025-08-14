package com.google.common.util.concurrent;

import com.google.common.base.Supplier;
import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Supplier f17706a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f17707b;

    public /* synthetic */ e(Supplier supplier, Callable callable) {
        this.f17706a = supplier;
        this.f17707b = callable;
    }

    public final Object call() {
        return Callables.lambda$threadRenaming$2(this.f17706a, this.f17707b);
    }
}
