package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore$storeFlagSecure$3$1", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {}, m = "invokeSuspend")
public final class vb extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ sb f23461a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f23462b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public vb(sb sbVar, boolean z10, d<? super vb> dVar) {
        super(2, dVar);
        this.f23461a = sbVar;
        this.f23462b = z10;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new vb(this.f23461a, this.f23462b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new vb(this.f23461a, this.f23462b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        u.b(obj);
        this.f23461a.f23269a.a("plaid_flag_secure", String.valueOf(this.f23462b));
        return Unit.f39065a;
    }
}
