package com.plaid.internal;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

public final class xf extends t implements Function1<String, Unit> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ wf f23632a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public xf(wf wfVar) {
        super(1);
        this.f23632a = wfVar;
    }

    public Object invoke(Object obj) {
        String str = (String) obj;
        td tdVar = this.f23632a.f23563e;
        if (tdVar == null) {
            tdVar = null;
        }
        View findViewWithTag = tdVar.f23327d.findViewWithTag(str);
        findViewWithTag.requestFocus();
        findViewWithTag.requestFocusFromTouch();
        return Unit.f39065a;
    }
}
