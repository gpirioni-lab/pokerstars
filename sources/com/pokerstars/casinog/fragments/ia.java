package com.pokerstars.casinog.fragments;

import ae.q1;
import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class ia implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q1 f24148a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ qa f24149b;

    public /* synthetic */ ia(q1 q1Var, qa qaVar) {
        this.f24148a = q1Var;
        this.f24149b = qaVar;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return qa.I1(this.f24148a, this.f24149b, textView, i10, keyEvent);
    }
}
