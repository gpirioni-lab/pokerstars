package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class CountrySelectItemViewHolder$onBind$1 extends t implements Function1<SNSCountryPicker.CountryItem, Unit> {
    final /* synthetic */ FormItem.CountrySelect $item;
    final /* synthetic */ SNSApplicantDataSelectionCountryFieldView $view;
    final /* synthetic */ CountrySelectItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    CountrySelectItemViewHolder$onBind$1(CountrySelectItemViewHolder countrySelectItemViewHolder, FormItem.CountrySelect countrySelect, SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView) {
        super(1);
        this.this$0 = countrySelectItemViewHolder;
        this.$item = countrySelect;
        this.$view = sNSApplicantDataSelectionCountryFieldView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((SNSCountryPicker.CountryItem) obj);
        return Unit.f39065a;
    }

    public final void invoke(@NotNull SNSCountryPicker.CountryItem countryItem) {
        FormFieldCallback callback = this.this$0.getCallback();
        if (callback != null) {
            FormItem.CountrySelect countrySelect = this.$item;
            callback.onValueChanged(countrySelect, FormItemViewUtilsKt.getValueForItem(this.$view, countrySelect));
        }
    }
}
