package com.sumsub.sns.core.presentation.form.viewadapter;

import com.sumsub.sns.core.presentation.form.model.FormItem;
import kotlin.Metadata;

@Metadata(bv = {}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0002*$\b\u0002\u0010\u0005\"\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u00032\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00040\u0003¨\u0006\u0006"}, d2 = {"Lcom/sumsub/sns/core/presentation/form/model/FormItem;", "", "asViewType", "Lcom/sumsub/sns/core/presentation/form/viewadapter/FormItemViewHolder;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "ItemViewHolder", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class FormItemAdapterKt {
    /* access modifiers changed from: private */
    public static final int asViewType(FormItem formItem) {
        if (formItem instanceof FormItem.Section) {
            return 4;
        }
        if (formItem instanceof FormItem.Text) {
            return 5;
        }
        if (formItem instanceof FormItem.Date) {
            return 6;
        }
        if (formItem instanceof FormItem.Title) {
            return 0;
        }
        if (formItem instanceof FormItem.Subtitle) {
            return 1;
        }
        if (formItem instanceof FormItem.Description) {
            return 2;
        }
        if (formItem instanceof FormItem.TextArea) {
            return 7;
        }
        if (formItem instanceof FormItem.Bool) {
            return 8;
        }
        if (formItem instanceof FormItem.DateTime) {
            return 9;
        }
        if (formItem instanceof FormItem.Phone) {
            return 10;
        }
        if (formItem instanceof FormItem.CountrySelect) {
            return 11;
        }
        if (formItem instanceof FormItem.Select) {
            return 12;
        }
        if (formItem instanceof FormItem.SelectDropdown) {
            return 13;
        }
        if (formItem instanceof FormItem.MultiSelect) {
            return 14;
        }
        if (formItem instanceof FormItem.FileAttachment) {
            return 15;
        }
        if (formItem instanceof FormItem.MultiFileAttachments) {
            return 16;
        }
        return 3;
    }
}
