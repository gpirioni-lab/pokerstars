package com.plaid.internal;

import kotlin.coroutines.jvm.internal.d;
import kotlin.coroutines.jvm.internal.f;
import org.jetbrains.annotations.NotNull;

@f(c = "com.plaid.internal.workflow.panes.headlessoauth.HeadlessOAuthViewModel", f = "HeadlessOAuthViewModel.kt", l = {91}, m = "openLoginUrl")
public final class l5 extends d {

    /* renamed from: a  reason: collision with root package name */
    public Object f22675a;

    /* renamed from: b  reason: collision with root package name */
    public Object f22676b;

    /* renamed from: c  reason: collision with root package name */
    public /* synthetic */ Object f22677c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ j5 f22678d;

    /* renamed from: e  reason: collision with root package name */
    public int f22679e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l5(j5 j5Var, kotlin.coroutines.d<? super l5> dVar) {
        super(dVar);
        this.f22678d = j5Var;
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        this.f22677c = obj;
        this.f22679e |= Integer.MIN_VALUE;
        return j5.a(this.f22678d, (String) null, (kotlin.coroutines.d) this);
    }
}
