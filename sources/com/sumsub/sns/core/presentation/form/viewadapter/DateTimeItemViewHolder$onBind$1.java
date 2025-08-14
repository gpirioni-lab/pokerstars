package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataDateTimeFieldView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class DateTimeItemViewHolder$onBind$1 extends t implements Function1<String, Unit> {
    final /* synthetic */ FormItem.DateTime $item;
    final /* synthetic */ SNSApplicantDataDateTimeFieldView $view;
    final /* synthetic */ DateTimeItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    DateTimeItemViewHolder$onBind$1(DateTimeItemViewHolder dateTimeItemViewHolder, FormItem.DateTime dateTime, SNSApplicantDataDateTimeFieldView sNSApplicantDataDateTimeFieldView) {
        super(1);
        this.this$0 = dateTimeItemViewHolder;
        this.$item = dateTime;
        this.$view = sNSApplicantDataDateTimeFieldView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(String str) {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            FormItem.DateTime dateTime = this.$item;
            callback.onValueChanged(dateTime, FormItemViewUtilsKt.getValueForItem(this.$view, dateTime));
        }
    }
}
