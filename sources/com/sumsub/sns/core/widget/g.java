package com.sumsub.sns.core.widget;

import com.google.android.material.datepicker.MaterialPickerOnPositiveButtonClickListener;
import java.util.Calendar;
import kotlin.jvm.internal.m0;

public final /* synthetic */ class g implements MaterialPickerOnPositiveButtonClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Calendar f34821a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SNSDateTimeInputLayout f34822b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ m0 f34823c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ m0 f34824d;

    public /* synthetic */ g(Calendar calendar, SNSDateTimeInputLayout sNSDateTimeInputLayout, m0 m0Var, m0 m0Var2) {
        this.f34821a = calendar;
        this.f34822b = sNSDateTimeInputLayout;
        this.f34823c = m0Var;
        this.f34824d = m0Var2;
    }

    public final void onPositiveButtonClick(Object obj) {
        SNSDateTimeInputLayout.m31showCalendar$lambda5$lambda4(this.f34821a, this.f34822b, this.f34823c, this.f34824d, (Long) obj);
    }
}
