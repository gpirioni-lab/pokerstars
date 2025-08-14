package com.sumsub.sns.core.presentation.form.viewutils;

import com.sumsub.sns.core.presentation.form.model.FieldError;
import com.sumsub.sns.core.presentation.form.model.FormItem;
import com.sumsub.sns.core.presentation.form.model.QuestionnaireResponseExtensionsKt;
import com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001a\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u0014\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u001a\f\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0000¨\u0006\u000b"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataPhoneFieldView;", "Lcom/sumsub/sns/core/presentation/form/model/FormItem$Phone;", "item", "Lcom/sumsub/sns/core/presentation/form/FormItemValueProvider;", "valueProvider", "", "setValueFromItem", "", "check", "", "getValueForItem", "idensic-mobile-sdk-ui_release"}, k = 2, mv = {1, 7, 1})
public final class PhoneViewKt {
    public static final boolean check(@NotNull SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView, @NotNull FormItem.Phone phone) {
        boolean z10;
        FieldError check = QuestionnaireResponseExtensionsKt.check(phone.getItem(), sNSApplicantDataPhoneFieldView.getPurePhoneNumber());
        boolean z11 = false;
        if (check == null) {
            check = FieldError.NOT_VALID;
            if (sNSApplicantDataPhoneFieldView.isValid() || !(!r.E(sNSApplicantDataPhoneFieldView.getPurePhoneNumber()))) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                check = null;
            }
        }
        if ((Intrinsics.a(phone.getItem().v(), Boolean.TRUE) && r.E(sNSApplicantDataPhoneFieldView.getPurePhoneNumber())) || check != null) {
            z11 = true;
        }
        return !z11;
    }

    public static final String getValueForItem(@NotNull SNSApplicantDataPhoneFieldView sNSApplicantDataPhoneFieldView) {
        String value = sNSApplicantDataPhoneFieldView.getValue();
        StringBuilder sb2 = new StringBuilder();
        int length = value.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = value.charAt(i10);
            if (!CharsKt__CharJVMKt.b(charAt)) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v0, resolved type: com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v1, resolved type: com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v3, resolved type: com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void setValueFromItem(@org.jetbrains.annotations.NotNull com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView r9, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.model.FormItem.Phone r10, @org.jetbrains.annotations.NotNull com.sumsub.sns.core.presentation.form.FormItemValueProvider r11) {
        /*
            java.util.Map r0 = r10.getCountriesMap()
            java.util.Set r0 = r0.entrySet()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.s.u(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L_0x0017:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0038
            java.lang.Object r2 = r0.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r3 = new com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem
            java.lang.Object r4 = r2.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r2 = r2.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r3.<init>(r4, r2)
            r1.add(r3)
            goto L_0x0017
        L_0x0038:
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L_0x003f
            return
        L_0x003f:
            java.util.Map r0 = r10.getPhoneMaskMap()
            java.lang.String r2 = r11.getValue(r10)
            if (r2 != 0) goto L_0x004b
            java.lang.String r2 = ""
        L_0x004b:
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x0053:
            boolean r3 = r0.hasNext()
            r4 = 0
            r5 = 0
            if (r3 == 0) goto L_0x0089
            java.lang.Object r3 = r0.next()
            r6 = r3
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 43
            r7.append(r8)
            java.lang.Object r6 = r6.getValue()
            com.sumsub.sns.core.data.model.remote.c r6 = (com.sumsub.sns.core.data.model.remote.c) r6
            java.lang.String r6 = r6.c()
            if (r6 != 0) goto L_0x007a
            java.lang.String r6 = "-1"
        L_0x007a:
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 2
            boolean r6 = kotlin.text.r.R(r2, r6, r4, r7, r5)
            if (r6 == 0) goto L_0x0053
            goto L_0x008a
        L_0x0089:
            r3 = r5
        L_0x008a:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.util.Iterator r0 = r1.iterator()
        L_0x0090:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L_0x00b2
            java.lang.Object r6 = r0.next()
            r7 = r6
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r7 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r7
            java.lang.String r7 = r7.getCode()
            if (r3 == 0) goto L_0x00aa
            java.lang.Object r8 = r3.getKey()
            java.lang.String r8 = (java.lang.String) r8
            goto L_0x00ab
        L_0x00aa:
            r8 = r5
        L_0x00ab:
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r8)
            if (r7 == 0) goto L_0x0090
            goto L_0x00b3
        L_0x00b2:
            r6 = r5
        L_0x00b3:
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r6 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r6
            if (r6 != 0) goto L_0x00de
            java.lang.String r0 = r10.getDefaultCountry()
            if (r0 == 0) goto L_0x00dd
            java.util.Iterator r3 = r1.iterator()
        L_0x00c1:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto L_0x00d9
            java.lang.Object r6 = r3.next()
            r7 = r6
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r7 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r7
            java.lang.String r7 = r7.getCode()
            boolean r7 = kotlin.jvm.internal.Intrinsics.a(r7, r0)
            if (r7 == 0) goto L_0x00c1
            goto L_0x00da
        L_0x00d9:
            r6 = r5
        L_0x00da:
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r6 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r6
            goto L_0x00de
        L_0x00dd:
            r6 = r5
        L_0x00de:
            int r0 = r2.length()
            if (r0 <= 0) goto L_0x00e5
            r4 = 1
        L_0x00e5:
            if (r4 == 0) goto L_0x0118
            com.sumsub.sns.core.presentation.form.model.FormItem r10 = com.sumsub.sns.core.presentation.form.model.FormItemExtensionsKt.getInternalCountryCodeItem(r10)
            java.lang.String r10 = r11.getValue(r10)
            if (r10 == 0) goto L_0x0114
            java.util.Iterator r11 = r1.iterator()
        L_0x00f5:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L_0x010d
            java.lang.Object r0 = r11.next()
            r1 = r0
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r1 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r1
            java.lang.String r1 = r1.getCode()
            boolean r1 = kotlin.jvm.internal.Intrinsics.a(r1, r10)
            if (r1 == 0) goto L_0x00f5
            r5 = r0
        L_0x010d:
            com.sumsub.sns.core.data.listener.SNSCountryPicker$CountryItem r5 = (com.sumsub.sns.core.data.listener.SNSCountryPicker.CountryItem) r5
            if (r5 == 0) goto L_0x0114
            r9.setCountry(r5)
        L_0x0114:
            r9.setValue(r2)
            goto L_0x011d
        L_0x0118:
            if (r6 == 0) goto L_0x011d
            r9.setCountry(r6)
        L_0x011d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.presentation.form.viewutils.PhoneViewKt.setValueFromItem(com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView, com.sumsub.sns.core.presentation.form.model.FormItem$Phone, com.sumsub.sns.core.presentation.form.FormItemValueProvider):void");
    }
}
