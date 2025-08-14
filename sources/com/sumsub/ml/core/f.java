package com.sumsub.ml.core;

import com.sumsub.ml.core.b;
import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class f implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f32553a;

    public /* synthetic */ f(b bVar) {
        this.f32553a = bVar;
    }

    public final Thread newThread(Runnable runnable) {
        return b.g.a(this.f32553a, runnable);
    }
}
