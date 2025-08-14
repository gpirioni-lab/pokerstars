package com.pokerstars.casinog.fragments;

import ae.q1;
import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class ba implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q1 f23880a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ qa f23881b;

    public /* synthetic */ ba(q1 q1Var, qa qaVar) {
        this.f23880a = q1Var;
        this.f23881b = qaVar;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return qa.F1(this.f23880a, this.f23881b, textView, i10, keyEvent);
    }
}
