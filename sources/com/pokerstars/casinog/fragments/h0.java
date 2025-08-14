package com.pokerstars.casinog.fragments;

import ae.s0;
import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class h0 implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ j0 f24089a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s0 f24090b;

    public /* synthetic */ h0(j0 j0Var, s0 s0Var) {
        this.f24089a = j0Var;
        this.f24090b = s0Var;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return j0.o1(this.f24089a, this.f24090b, textView, i10, keyEvent);
    }
}
