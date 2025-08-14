package com.plaid.internal;

import com.plaid.internal.bg;
import com.plaid.internal.core.protos.link.workflow.nodes.panes.Common$SDKEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.t;

public final class yf extends t implements Function0<Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wf f23666a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public yf(wf wfVar) {
        super(0);
        this.f23666a = wfVar;
    }

    public Object invoke() {
        wf wfVar = this.f23666a;
        int i10 = wf.f23562g;
        bg bgVar = (bg) wfVar.b();
        bgVar.getClass();
        bgVar.a(bg.b.f21556d, (List<Common$SDKEvent>) null);
        return Unit.f39065a;
    }
}
