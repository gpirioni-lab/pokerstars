package com.sumsub.sns.core.widget;

import android.view.View;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class k implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f34831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSErrorBottomSheetView f34832b;

    public /* synthetic */ k(Function0 function0, SNSErrorBottomSheetView sNSErrorBottomSheetView) {
        this.f34831a = function0;
        this.f34832b = sNSErrorBottomSheetView;
    }

    public final void onClick(View view) {
        SNSErrorBottomSheetView.m34show$lambda6(this.f34831a, this.f34832b, view);
    }
}
