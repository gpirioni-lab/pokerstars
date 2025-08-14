package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel$onOutOfProcessOpened$1", f = "OutOfProcessWebviewViewModel.kt", l = {140, 141}, m = "invokeSuspend")
public final class pa extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23104a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ma f23105b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public pa(ma maVar, d<? super pa> dVar) {
        super(2, dVar);
        this.f23105b = maVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new pa(this.f23105b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new pa(this.f23105b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23104a;
        if (i10 == 0) {
            u.b(obj);
            pg c10 = this.f23105b.c();
            this.f23104a = 1;
            if (c10.c(this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else if (i10 == 2) {
            u.b(obj);
            return Unit.f39065a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ma maVar = this.f23105b;
        this.f23104a = 2;
        if (ma.a(maVar, this) == f10) {
            return f10;
        }
        return Unit.f39065a;
    }
}
