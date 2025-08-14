package com.sumsub.sns.core.widget.applicantData;

import android.widget.CompoundButton;

public final /* synthetic */ class e implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataRadioGroupView f34803a;

    public /* synthetic */ e(SNSApplicantDataRadioGroupView sNSApplicantDataRadioGroupView) {
        this.f34803a = sNSApplicantDataRadioGroupView;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        SNSApplicantDataRadioGroupView.m47_set_items_$lambda4$lambda3$lambda2(this.f34803a, compoundButton, z10);
    }
}
