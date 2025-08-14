package com.sumsub.sns.core.widget;

import android.view.View;

public final /* synthetic */ class e implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSDateTimeInputLayout f34819a;

    public /* synthetic */ e(SNSDateTimeInputLayout sNSDateTimeInputLayout) {
        this.f34819a = sNSDateTimeInputLayout;
    }

    public final void onFocusChange(View view, boolean z10) {
        SNSDateTimeInputLayout.m29addView$lambda0(this.f34819a, view, z10);
    }
}
