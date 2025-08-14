package com.plaid.internal;

import com.plaid.internal.core.crashreporting.internal.models.Crash;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.core.crashreporting.PlaidCrashReporter$sendTestCrash$1", f = "PlaidCrashReporter.kt", l = {74}, m = "invokeSuspend")
public final class ac extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f21495a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ bc f21496b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RuntimeException f21497c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ac(bc bcVar, RuntimeException runtimeException, d<? super ac> dVar) {
        super(2, dVar);
        this.f21496b = bcVar;
        this.f21497c = runtimeException;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new ac(this.f21496b, this.f21497c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new ac(this.f21496b, this.f21497c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f21495a;
        if (i10 == 0) {
            u.b(obj);
            bc bcVar = this.f21496b;
            c4 c4Var = bcVar.f21538c;
            Crash a10 = bcVar.f21537b.a((Throwable) this.f21497c);
            this.f21495a = 1;
            if (c4Var.a(a10, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f39065a;
    }
}
