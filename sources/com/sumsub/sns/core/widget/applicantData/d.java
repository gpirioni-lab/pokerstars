package com.sumsub.sns.core.widget.applicantData;

import android.widget.CompoundButton;

public final /* synthetic */ class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataMutilselectFieldView f34802a;

    public /* synthetic */ d(SNSApplicantDataMutilselectFieldView sNSApplicantDataMutilselectFieldView) {
        this.f34802a = sNSApplicantDataMutilselectFieldView;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        SNSApplicantDataMutilselectFieldView.m46_set_items_$lambda5$lambda4$lambda3(this.f34802a, compoundButton, z10);
    }
}
