package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import com.plaid.internal.q0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

public final class o0 extends t implements Function0<Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ n0 f22984a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o0(n0 n0Var) {
        super(0);
        this.f22984a = n0Var;
    }

    public Object invoke() {
        n0 n0Var = this.f22984a;
        int i10 = n0.f22865f;
        q0 q0Var = (q0) n0Var.b();
        q0Var.getClass();
        q0Var.a((ButtonWithAccordionPaneOuterClass$ButtonWithAccordionPane.Actions.b) q0.b.f23144d.getValue(), (Common$SDKEvent) null);
        return Unit.f39065a;
    }
}
