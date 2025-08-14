package com.plaid.internal;

import com.plaid.internal.core.protos.link.workflow.nodes.panes.ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

public final class f1 extends t implements Function0<Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e1 f22119a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f1(e1 e1Var) {
        super(0);
        this.f22119a = e1Var;
    }

    public Object invoke() {
        e1 e1Var = this.f22119a;
        int i10 = e1.f22069f;
        i1 i1Var = (i1) e1Var.b();
        i1Var.a((ButtonWithWebviewPaneOuterClass$ButtonWithWebviewPane.Actions.b) i1Var.f22346k.getValue(), (Common$SDKEvent) null);
        return Unit.f39065a;
    }
}
