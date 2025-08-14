package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane;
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

@f(c = "com.plaid.internal.workflow.panes.buttonwithaccordion.ButtonWithAccordionViewModel$rendering$1", f = "ButtonWithAccordionViewModel.kt", l = {33}, m = "invokeSuspend")
public final class r0 extends l implements Function2<m0, d<? super ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering>, Object> {

    /* renamed from: a  reason: collision with root package name */
    public int f23208a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q0 f23209b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r0(q0 q0Var, d<? super r0> dVar) {
        super(2, dVar);
        this.f23209b = q0Var;
    }

    @NotNull
    public final d<Unit> create(Object obj, @NotNull d<?> dVar) {
        return new r0(this.f23209b, dVar);
    }

    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) obj;
        return new r0(this.f23209b, (d) obj2).invokeSuspend(Unit.f39065a);
    }

    public final Object invokeSuspend(@NotNull Object obj) {
        Object f10 = d.f();
        int i10 = this.f23208a;
        if (i10 == 0) {
            u.b(obj);
            w<ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Rendering> wVar = this.f23209b.f23134h;
            this.f23208a = 1;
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
