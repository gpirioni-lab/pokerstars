package com.sumsub.ml.core;

import com.sumsub.ml.core.b;
import java.util.concurrent.ThreadFactory;

public final /* synthetic */ class d implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f32550a;

    public /* synthetic */ d(b bVar) {
        this.f32550a = bVar;
    }

    public final Thread newThread(Runnable runnable) {
        return b.c.a(this.f32550a, runnable);
    }
}
