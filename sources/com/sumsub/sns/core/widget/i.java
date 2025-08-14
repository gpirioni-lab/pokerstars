package com.sumsub.sns.core.widget;

import android.view.View;

public final /* synthetic */ class i implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ boolean f34828a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSErrorBottomSheetView f34829b;

    public /* synthetic */ i(boolean z10, SNSErrorBottomSheetView sNSErrorBottomSheetView) {
        this.f34828a = z10;
        this.f34829b = sNSErrorBottomSheetView;
    }

    public final void onClick(View view) {
        SNSErrorBottomSheetView.m33_set_dismissOnTouchOutside_$lambda0(this.f34828a, this.f34829b, view);
    }
}
