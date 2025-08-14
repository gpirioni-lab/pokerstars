package com.sumsub.ml.core;

import com.sumsub.ml.core.b;
import java.util.concurrent.Callable;

public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f32551a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f32552b;

    public /* synthetic */ e(b bVar, Object obj) {
        this.f32551a = bVar;
        this.f32552b = obj;
    }

    public final Object call() {
        return b.f.a(this.f32551a, this.f32552b);
    }
}
