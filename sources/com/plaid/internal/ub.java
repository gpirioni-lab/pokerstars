package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore$readStatusBarColor$2", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {}, m = "invokeSuspend")
public final class ub extends l implements Function2<m0, d<? super String>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ sb f23384a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ub(sb sbVar, d<? super ub> dVar) {
        super(2, dVar);
        this.f23384a = sbVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ub(this.f23384a, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new ub(this.f23384a, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        u.b(obj);
        return this.f23384a.f23269a.b("plaid_status_bar_color");
    }
}
