package com.sumsub.sns.core.widget.applicantData;

import android.content.DialogInterface;

public final /* synthetic */ class k implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataSelectionFieldView f34810a;

    public /* synthetic */ k(SNSApplicantDataSelectionFieldView sNSApplicantDataSelectionFieldView) {
        this.f34810a = sNSApplicantDataSelectionFieldView;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        SNSApplicantDataSelectionFieldView.m54showDialog$lambda3(this.f34810a, dialogInterface);
    }
}
