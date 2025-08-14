package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.link.LinkActivityViewModel$onActivityReady$1", f = "LinkActivityViewModel.kt", l = {59, 61}, m = "invokeSuspend")
public final class i7 extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22367a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ le f22368b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j7 f22369c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i7(le leVar, j7 j7Var, d<? super i7> dVar) {
        super(2, dVar);
        this.f22368b = leVar;
        this.f22369c = j7Var;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new i7(this.f22368b, this.f22369c, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new i7(this.f22368b, this.f22369c, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22367a;
        if (i10 == 0) {
            u.b(obj);
            if (this.f22368b == null) {
                q7 a10 = this.f22369c.a();
                this.f22367a = 1;
                if (a10.b((d<? super Unit>) this) == f10) {
                    return f10;
                }
            } else {
                q7 a11 = this.f22369c.a();
                le leVar = this.f22368b;
                this.f22367a = 2;
                if (a11.a(leVar, (d<? super Unit>) this) == f10) {
                    return f10;
                }
            }
        } else if (i10 == 1 || i10 == 2) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.f39065a;
    }
}
