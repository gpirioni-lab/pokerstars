package com.sumsub.sns.core.presentation.form.viewadapter;

import android.os.Bundle;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.presentation.form.FormFieldCallback;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.FormItemExtensionsKt;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017J \u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0014R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0014\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/viewadapter/PhoneItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataPhoneFieldView;", "view", "item", "", "itemCount", "", "onBind", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "callback", "Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "getCallback", "()Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;", "setCallback", "(Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "internalCountryCodeItem", "Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "internalCountryPhoneCodeItem", "itemView", "<init>", "(Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataPhoneFieldView;Lcom/sumsub/sns/core/presentation/form/FormFieldCallback;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class PhoneItemViewHolder extends FormItemViewHolder<FormItem.Phone, SNSApplicantDataPhoneFieldView> {
    private FormFieldCallback callback;
    /* access modifiers changed from: private */
    public FormItem internalCountryCodeItem;
    /* access modifiers changed from: private */
    public FormItem internalCountryPhoneCodeItem;

    public PhoneItemViewHolder(@NotNull SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView, FormFieldCallback formFieldCallback) {
        super(sNSApplicantDataPhoneFieldView);
        this.callback = formFieldCallback;
    }

    public final FormFieldCallback getCallback() {
        return this.callback;
    }

    /* access modifiers changed from: protected */
    public void onBind(@NotNull SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView, @NotNull FormItem.Phone phone, int i10) {
        this.internalCountryCodeItem = FormItemExtensionsKt.getInternalCountryCodeItem(phone);
        this.internalCountryPhoneCodeItem = FormItemExtensionsKt.getInternalCountryPhoneCodeItem(phone);
        Set<Map.Entry<String, String>> entrySet = phone.getCountriesMap().entrySet();
        ArrayList arrayList = new ArrayList(s.u(entrySet, 10));
        for (Map.Entry entry : entrySet) {
            arrayList.add(new SNSCountryPicker.CountryItem((String) entry.getKey(), (String) entry.getValue()));
        }
        if (!arrayList.isEmpty()) {
            sNSApplicantDataPhoneFieldView.clear();
            Map<String, String> countriesMap = phone.getCountriesMap();
            Map<String, c> phoneMaskMap = phone.getPhoneMaskMap();
            PhoneNumberKit phoneNumberKit = new PhoneNumberKit(countriesMap, phoneMaskMap, phone.getSectionId() + '.' + phone.getItem().p(), new PhoneItemViewHolder$onBind$phoneNumberKit$1(this, phone));
            sNSApplicantDataPhoneFieldView.setPhoneNumberPurifier(new PhoneItemViewHolder$onBind$1(phoneNumberKit));
            if (!phone.getSkipInvalidValues()) {
                sNSApplicantDataPhoneFieldView.setPhoneNumberValidator(new PhoneItemViewHolder$onBind$2(phoneNumberKit));
            }
            PhoneNumberKit.attachToInput$default(phoneNumberKit, sNSApplicantDataPhoneFieldView.getPhoneInputLayout(), arrayList, (SNSCountryPicker.CountryItem) null, (Bundle) null, 8, (Object) null);
            sNSApplicantDataPhoneFieldView.setTextChangedCallback(new PhoneItemViewHolder$onBind$3(phoneNumberKit, this, phone, sNSApplicantDataPhoneFieldView));
            sNSApplicantDataPhoneFieldView.setOnClear(new PhoneItemViewHolder$onBind$4(phoneNumberKit, this));
        }
    }
}
