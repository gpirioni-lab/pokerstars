package com.sumsub.sns.core.presentation.form.viewadapter;

import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.datepicker.DateValidatorPointBackward;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataCalendarFieldView;
import java.util.Calendar;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/CalendarItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Date;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataCalendarFieldView;", "view", "item", "", "itemCount", "", "onBind", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "callback", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "setCallback", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "itemView", "<init>", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataCalendarFieldView;Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class CalendarItemViewHolder extends FormItemViewHolder<FormItem.Date, SNSApplicantDataCalendarFieldView> {
    private FormFieldCallback callback;

    public CalendarItemViewHolder(@NotNull SNSApplicantDataCalendarFieldView sNSApplicantDataCalendarFieldView, FormFieldCallback formFieldCallback) {
        super(sNSApplicantDataCalendarFieldView);
        this.callback = formFieldCallback;
    }

    public final FormFieldCallback getCallback() {
        return this.callback;
    }

    /* access modifiers changed from: protected */
    public void onBind(@NotNull SNSApplicantDataCalendarFieldView sNSApplicantDataCalendarFieldView, @NotNull FormItem.Date date, int i10) {
        if (date.getOnlyPastDates()) {
            Calendar instance = Calendar.getInstance();
            instance.add(5, -1);
            sNSApplicantDataCalendarFieldView.setConstraints(new CalendarConstraints.Builder().setValidator(DateValidatorPointBackward.before(instance.getTime().getTime())).build());
        }
        sNSApplicantDataCalendarFieldView.setTextChangedCallback(new CalendarItemViewHolder$onBind$1(this, date, sNSApplicantDataCalendarFieldView));
    }
}
