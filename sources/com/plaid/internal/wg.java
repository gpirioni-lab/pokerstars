package com.plaid.internal;

import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.webview.WebviewViewModel$trackWebviewFallbackOpen$1", f = "WebviewViewModel.kt", l = {90}, m = "invokeSuspend")
public final class wg extends l implements Function2<m0, d<? super Unit>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ vg f23577b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public wg(vg vgVar, d<? super wg> dVar) {
        super(2, dVar);
        this.f23577b = vgVar;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new wg(this.f23577b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new wg(this.f23577b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23576a;
        if (i10 == 0) {
            u.b(obj);
            pg pgVar = this.f23577b.f23481g;
            if (pgVar == null) {
                pgVar = null;
            }
            this.f23576a = 1;
            if (pgVar.c(this) == f10) {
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
