package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.FormItemViewUtilsKt;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.t;
import wg.a;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "value", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class PhoneItemViewHolder$onBind$3 extends t implements Function1<String, Unit> {
    final /* synthetic */ FormItem.Phone $item;
    final /* synthetic */ PhoneNumberKit $phoneNumberKit;
    final /* synthetic */ SNSApplicantDataPhoneFieldView $view;
    final /* synthetic */ PhoneItemViewHolder this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    PhoneItemViewHolder$onBind$3(PhoneNumberKit phoneNumberKit, PhoneItemViewHolder phoneItemViewHolder, FormItem.Phone phone, SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView) {
        super(1);
        this.$phoneNumberKit = phoneNumberKit;
        this.this$0 = phoneItemViewHolder;
        this.$item = phone;
        this.$view = sNSApplicantDataPhoneFieldView;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.f39065a;
    }

    public final void invoke(String str) {
        PhoneItemViewHolder phoneItemViewHolder;
        FormFieldCallback callback;
        PhoneItemViewHolder phoneItemViewHolder2;
        FormFieldCallback callback2;
        a.d(com.sumsub.log.a.f32454a, "SNSApplicantDataPhoneFieldView", "textChangedCallback: " + str, (Throwable) null, 4, (Object) null);
        SNSCountryPicker.CountryItem country = this.$phoneNumberKit.getCountry();
        FormItem formItem = null;
        if (!(country == null || (callback2 = phoneItemViewHolder2.getCallback()) == null)) {
            FormItem access$getInternalCountryCodeItem$p = (phoneItemViewHolder2 = this.this$0).internalCountryCodeItem;
            if (access$getInternalCountryCodeItem$p == null) {
                access$getInternalCountryCodeItem$p = null;
            }
            callback2.onValueChanged(access$getInternalCountryCodeItem$p, country.getCode());
        }
        c mask = this.$phoneNumberKit.getMask();
        if (!(mask == null || (callback = phoneItemViewHolder.getCallback()) == null)) {
            FormItem access$getInternalCountryPhoneCodeItem$p = (phoneItemViewHolder = this.this$0).internalCountryPhoneCodeItem;
            if (access$getInternalCountryPhoneCodeItem$p != null) {
                formItem = access$getInternalCountryPhoneCodeItem$p;
            }
            callback.onValueChanged(formItem, mask.c());
        }
        FormFieldCallback callback3 = this.this$0.getCallback();
        if (callback3 != null) {
            FormItem.Phone phone = this.$item;
            callback3.onValueChanged(phone, FormItemViewUtilsKt.getValueForItem(this.$view, phone));
        }
    }
}
