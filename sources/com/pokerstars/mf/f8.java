package com.pokerstars.mf;

import android.view.View;

public final /* synthetic */ class f8 implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f31170a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f31171b;

    public /* synthetic */ f8(View.OnFocusChangeListener onFocusChangeListener, View.OnFocusChangeListener onFocusChangeListener2) {
        this.f31170a = onFocusChangeListener;
        this.f31171b = onFocusChangeListener2;
    }

    public final void onFocusChange(View view, boolean z10) {
        l8.A(this.f31170a, this.f31171b, view, z10);
    }
}
