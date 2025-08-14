package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataBoolFieldView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class BoolItemViewHolder$onBind$1 extends t implements Function1<Boolean, Unit> {
    final /* synthetic */ FormItem.Bool $item;
    final /* synthetic */ SNSApplicantDataBoolFieldView $view;
    final /* synthetic */ BoolItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    BoolItemViewHolder$onBind$1(BoolItemViewHolder boolItemViewHolder, FormItem.Bool bool, SNSApplicantDataBoolFieldView sNSApplicantDataBoolFieldView) {
        super(1);
        this.this$0 = boolItemViewHolder;
        this.$item = bool;
        this.$view = sNSApplicantDataBoolFieldView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.f39065a;
    }

    public final void invoke(boolean z10) {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            FormItem.Bool bool = this.$item;
            callback.onValueChanged(bool, FormItemViewUtilsKt.getValueForItem(this.$view, bool));
        }
    }
}
