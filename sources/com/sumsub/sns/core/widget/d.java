package com.sumsub.sns.core.widget;

import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import java.text.DateFormat;
import java.util.Calendar;

public final /* synthetic */ class d implements MaterialPickerOnPositiveButtonClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Calendar f34816a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSDateInputLayout f34817b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DateFormat f34818c;

    public /* synthetic */ d(Calendar calendar, SNSDateInputLayout sNSDateInputLayout, DateFormat dateFormat) {
        this.f34816a = calendar;
        this.f34817b = sNSDateInputLayout;
        this.f34818c = dateFormat;
    }

    public final void onPositiveButtonClick(Object obj) {
        SNSDateInputLayout.m28showCalendar$lambda7$lambda6(this.f34816a, this.f34817b, this.f34818c, (Long) obj);
    }
}
