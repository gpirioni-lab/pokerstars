package com.plaid.internal;

import com.pokerstars.mpsrv.mpsrvConstants;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.b;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.globalvalues.PlaidClientSideOnlyConfigurationStore$readNoLoadingUi$2", f = "PlaidClientSideOnlyConfigurationStore.kt", l = {}, m = "invokeSuspend")
public final class tb extends l implements Function2<m0, d<? super Boolean>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ sb f23322a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public tb(sb sbVar, d<? super tb> dVar) {
        super(2, dVar);
        this.f23322a = sbVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new tb(this.f23322a, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new tb(this.f23322a, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object unused = d.f();
        u.b(obj);
        return b.a(Intrinsics.a(this.f23322a.f23269a.b("plaid_no_loading_ui"), mpsrvConstants.PYRC2LTrue));
    }
}
