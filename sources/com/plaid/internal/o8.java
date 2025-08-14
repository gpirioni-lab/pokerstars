package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.LinkWorkflowAnalytics", f = "LinkWorkflowAnalytics.kt", l = {170, 177, 179}, m = "sendAllAnalyticsEventsToServer")
public final class o8 extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f22990a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22991b;

    /* renamed from: c  reason: collision with root package name */
    public Object f22992c;

    /* renamed from: d  reason: collision with root package name */
    public /* synthetic */ Object f22993d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ p8 f22994e;

    /* renamed from: f  reason: collision with root package name */
    public int f22995f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o8(p8 p8Var, kotlin.coroutines.d<? super o8> dVar) {
        super(dVar);
        this.f22994e = p8Var;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22993d = obj;
        this.f22995f |= Integer.MIN_VALUE;
        return p8.a(this.f22994e, (kotlin.coroutines.d) this);
    }
}
