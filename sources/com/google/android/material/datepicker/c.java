package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText[] f17479a;

    public /* synthetic */ c(EditText[] editTextArr) {
        this.f17479a = editTextArr;
    }

    public final void onFocusChange(View view, boolean z10) {
        d.a(this.f17479a, view, z10);
    }
}
