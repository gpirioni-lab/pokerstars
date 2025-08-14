package com.plaid.internal;

import java.lang.reflect.Type;
import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.core.crashreporting.internal.CrashStorage", f = "CrashStorage.kt", l = {53}, m = "loadEvents")
public final class z3 extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f23671a;

    /* renamed from: b  reason: collision with root package name */
    public Object f23672b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ Object f23673c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w3 f23674d;

    /* renamed from: e  reason: collision with root package name */
    public int f23675e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public z3(w3 w3Var, kotlin.coroutines.d<? super z3> dVar) {
        super(dVar);
        this.f23674d = w3Var;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f23673c = obj;
        this.f23675e |= Integer.MIN_VALUE;
        return w3.a(this.f23674d, (String) null, (Type) null, this);
    }
}
