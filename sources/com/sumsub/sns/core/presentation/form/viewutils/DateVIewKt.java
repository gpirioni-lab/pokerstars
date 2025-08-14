package com.sumsub.sns.core.presentation.form.viewutils;

import android.annotation.SuppressLint;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\"\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataCalendarFieldView;", "", "aValue", "", "setValueFromItem", "getValueForItem", "Ljava/text/SimpleDateFormat;", "backEndDateFormat", "Ljava/text/SimpleDateFormat;", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class DateVIewKt {
    @NotNull
    @SuppressLint({"ConstantLocale"})
    private static final SimpleDateFormat backEndDateFormat;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        backEndDateFormat = simpleDateFormat;
    }

    public static final String getValueForItem(@NotNull SNSApplicantDataCalendarFieldView sNSApplicantDataCalendarFieldView) {
        Date selectedDate = sNSApplicantDataCalendarFieldView.getSelectedDate();
        if (selectedDate != null) {
            return backEndDateFormat.format(selectedDate);
        }
        return null;
    }

    public static final void setValueFromItem(@NotNull SNSApplicantDataCalendarFieldView sNSApplicantDataCalendarFieldView, String str) {
        Date date;
        if (str != null) {
            try {
                date = backEndDateFormat.parse(str);
            } catch (Exception unused) {
            }
            sNSApplicantDataCalendarFieldView.setSelectedDate(date);
        }
        date = null;
        sNSApplicantDataCalendarFieldView.setSelectedDate(date);
    }
}
