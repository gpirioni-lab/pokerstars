package com.sumsub.sns.core.presentation.form.viewutils;

import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataSelectionCountryFieldView;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¨\u0006\u0007"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataSelectionCountryFieldView;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$CountrySelect;", "item", "", "aValue", "", "setValueFromItem", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class CountrySelectKt {
    public static final void setValueFromItem(@NotNull SNSApplicantDataSelectionCountryFieldView sNSApplicantDataSelectionCountryFieldView, @NotNull FormItem.CountrySelect countrySelect, String str) {
        Map<String, String> countriesMap = countrySelect.getCountriesMap();
        String str2 = "";
        if (str == null) {
            str = str2;
        }
        String str3 = countriesMap.get(str);
        if (str3 != null) {
            str2 = str3;
        }
        sNSApplicantDataSelectionCountryFieldView.setValue(str2);
    }
}
