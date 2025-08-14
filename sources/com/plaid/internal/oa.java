package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.webview.OutOfProcessWebviewViewModel$onOutOfProcessClosed$3$1", f = "OutOfProcessWebviewViewModel.kt", l = {155}, m = "invokeSuspend")
public final class oa extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22996a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ma f22997b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public oa(ma maVar, d<? super oa> dVar) {
        super(2, dVar);
        this.f22997b = maVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new oa(this.f22997b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new oa(this.f22997b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22996a;
        if (i10 == 0) {
            u.b(obj);
            ma maVar = this.f22997b;
            this.f22996a = 1;
            if (ma.a(maVar, this) == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f22997b.a().f22634c = true;
        return Unit.f39065a;
    }
}
