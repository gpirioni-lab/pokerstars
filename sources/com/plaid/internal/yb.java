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

@f(c = "com.plaid.internal.core.crashreporting.internal.PlaidCrashHandler$handleCrash$1", f = "PlaidCrashHandler.kt", l = {41}, m = "invokeSuspend")
public final class yb extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ zb f23656b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Throwable f23657c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public yb(zb zbVar, Throwable th2, d<? super yb> dVar) {
        super(2, dVar);
        this.f23656b = zbVar;
        this.f23657c = th2;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new yb(this.f23656b, this.f23657c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new yb(this.f23656b, this.f23657c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23655a;
        if (i10 == 0) {
            u.b(obj);
            zb zbVar = this.f23656b;
            c4 c4Var = zbVar.f23692b;
            Crash a10 = zbVar.f23691a.a(this.f23657c);
            this.f23655a = 1;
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
