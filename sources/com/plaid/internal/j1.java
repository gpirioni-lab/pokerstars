package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function2;
import ln.m0;
import on.h;
import on.w;
import org.jetbrains.annotations.NotNull;
import sk.u;

@f(c = "com.plaid.internal.workflow.panes.buttonwithwebview.ButtonWithWebviewViewModel$rendering$1", f = "ButtonWithWebviewViewModel.kt", l = {54}, m = "invokeSuspend")
public final class j1 extends l implements Function2<m0, d<? super ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f22404a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i1 f22405b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j1(i1 i1Var, d<? super j1> dVar) {
        super(2, dVar);
        this.f22405b = i1Var;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new j1(this.f22405b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new j1(this.f22405b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f22404a;
        if (i10 == 0) {
            u.b(obj);
            w<ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Rendering> wVar = this.f22405b.f22347l;
            this.f22404a = 1;
            obj = h.x(wVar, this);
            if (obj == f10) {
                return f10;
            }
        } else if (i10 == 1) {
            u.b(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
