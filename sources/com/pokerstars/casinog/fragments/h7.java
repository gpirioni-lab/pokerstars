package com.pokerstars.casinog.fragments;

import android.view.View;
import android.widget.Button;

public final /* synthetic */ class h7 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Button f24101a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f24102b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ j7 f24103c;

    public /* synthetic */ h7(Button button, Runnable runnable, j7 j7Var) {
        this.f24101a = button;
        this.f24102b = runnable;
        this.f24103c = j7Var;
    }

    public final void onClick(View view) {
        j7.s1(this.f24101a, this.f24102b, this.f24103c, view);
    }
}
