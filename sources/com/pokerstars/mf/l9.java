package com.pokerstars.mf;

import com.pokerstars.mpbba.api.Navigator;

public final /* synthetic */ class l9 implements Navigator.OnCompletedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o9 f31352a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CharSequence f31353b;

    public /* synthetic */ l9(o9 o9Var, CharSequence charSequence) {
        this.f31352a = o9Var;
        this.f31353b = charSequence;
    }

    public final void onCompleted(Navigator.ActionResult actionResult) {
        this.f31352a.u(this.f31353b, actionResult);
    }
}
