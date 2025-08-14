package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.OutOfProcessWebviewPolling", f = "OutOfProcessWebviewPolling.kt", l = {44, 45}, m = "pollOnChannel")
public final class ja extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f22578a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22579b;

    /* renamed from: c  reason: collision with root package name */
    public Object f22580c;

    /* renamed from: d  reason: collision with root package name */
    public Object f22581d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f22582e;

    /* renamed from: f  reason: collision with root package name */
    public /* synthetic */ Object f22583f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ ka f22584g;

    /* renamed from: h  reason: collision with root package name */
    public int f22585h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ja(ka kaVar, kotlin.coroutines.d<? super ja> dVar) {
        super(dVar);
        this.f22584g = kaVar;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22583f = obj;
        this.f22585h |= Integer.MIN_VALUE;
        return ka.a(this.f22584g, (aa) null, (fa) null, this);
    }
}
