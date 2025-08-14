package com.sumsub.sns.core.widget;

import android.view.View;

public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSDateInputLayout f34814a;

    public /* synthetic */ b(SNSDateInputLayout sNSDateInputLayout) {
        this.f34814a = sNSDateInputLayout;
    }

    public final void onFocusChange(View view, boolean z10) {
        SNSDateInputLayout.m26addView$lambda0(this.f34814a, view, z10);
    }
}
