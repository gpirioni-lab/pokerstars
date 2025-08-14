package com.sumsub.sns.core.widget.applicantData;

import android.widget.CompoundButton;
import kotlin.jvm.functions.Function1;

public final /* synthetic */ class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SNSApplicantDataBoolFieldView f34797a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Function1 f34798b;

    public /* synthetic */ a(SNSApplicantDataBoolFieldView sNSApplicantDataBoolFieldView, Function1 function1) {
        this.f34797a = sNSApplicantDataBoolFieldView;
        this.f34798b = function1;
    }

    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        SNSApplicantDataBoolFieldView.m43_set_onCheckedChanged_$lambda0(this.f34797a, this.f34798b, compoundButton, z10);
    }
}
