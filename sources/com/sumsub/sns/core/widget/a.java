package com.sumsub.sns.core.widget;

import android.view.KeyEvent;
import android.widget.TextView;

public final /* synthetic */ class a implements TextView.OnEditorActionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataFieldView f34795a;

    public /* synthetic */ a(SNSApplicantDataFieldView sNSApplicantDataFieldView) {
        this.f34795a = sNSApplicantDataFieldView;
    }

    public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
        return SNSApplicantDataFieldView.m25lambda3$lambda2(this.f34795a, textView, i10, keyEvent);
    }
}
