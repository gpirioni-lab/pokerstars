package com.sumsub.sns.core.widget;

import android.view.View;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class l implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function0 f34833a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSErrorBottomSheetView f34834b;

    public /* synthetic */ l(Function0 function0, SNSErrorBottomSheetView sNSErrorBottomSheetView) {
        this.f34833a = function0;
        this.f34834b = sNSErrorBottomSheetView;
    }

    public final void onClick(View view) {
        SNSErrorBottomSheetView.m35show$lambda7(this.f34833a, this.f34834b, view);
    }
}
