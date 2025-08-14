package com.sumsub.sns.core.widget.applicantData;

import android.view.View;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataFileFieldView;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataFileFieldView f34799a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataFileFieldView.Attachment f34800b;

    public /* synthetic */ b(SNSApplicantDataFileFieldView sNSApplicantDataFileFieldView, SNSApplicantDataFileFieldView.Attachment attachment) {
        this.f34799a = sNSApplicantDataFileFieldView;
        this.f34800b = attachment;
    }

    public final void onClick(View view) {
        SNSApplicantDataFileFieldView.m44populateViewItems$lambda6$lambda5$lambda4(this.f34799a, this.f34800b, view);
    }
}
