package com.sumsub.sns.core.widget;

import android.view.View;
import com.google.android.material.timepicker.MaterialTimePicker;
import java.util.Calendar;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Calendar f34825a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MaterialTimePicker f34826b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SNSDateTimeInputLayout f34827c;

    public /* synthetic */ h(Calendar calendar, MaterialTimePicker materialTimePicker, SNSDateTimeInputLayout sNSDateTimeInputLayout) {
        this.f34825a = calendar;
        this.f34826b = materialTimePicker;
        this.f34827c = sNSDateTimeInputLayout;
    }

    public final void onClick(View view) {
        SNSDateTimeInputLayout.m32showTime$lambda8(this.f34825a, this.f34826b, this.f34827c, view);
    }
}
