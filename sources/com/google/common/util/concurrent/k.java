package com.google.common.util.concurrent;

import com.google.common.util.concurrent.SimpleTimeLimiter;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Method f17716a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f17717b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object[] f17718c;

    public /* synthetic */ k(Method method, Object obj, Object[] objArr) {
        this.f17716a = method;
        this.f17717b = obj;
        this.f17718c = objArr;
    }

    public final Object call() {
        return SimpleTimeLimiter.AnonymousClass1.lambda$invoke$0(this.f17716a, this.f17717b, this.f17718c);
    }
}
