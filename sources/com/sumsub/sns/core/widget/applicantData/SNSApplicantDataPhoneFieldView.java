package com.sumsub.sns.core.widget.applicantData;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.Spanned;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.material.textfield.TextInputLayout;
import com.sumsub.sns.core.R$attr;
import com.sumsub.sns.core.R$id;
import com.sumsub.sns.core.R$layout;
import com.sumsub.sns.core.R$style;
import com.sumsub.sns.core.R$styleable;
import com.sumsub.sns.core.common.h;
import com.sumsub.sns.core.data.listener.SNSCountryPicker;
import com.sumsub.sns.core.widget.SNSFlaggedInputLayout;
import com.sumsub.sns.core.widget.autocompletePhone.Constants;
import com.sumsub.sns.core.widget.autocompletePhone.PhoneNumberKit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010'\u001a\u00020&\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\b\b\u0002\u0010+\u001a\u00020*\u0012\b\b\u0002\u0010,\u001a\u00020*¢\u0006\u0004\b-\u0010.J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR0\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0019\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u001a\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR(\u0010%\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f8V@VX\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006/"}, d2 = {"Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataPhoneFieldView;", "Lcom/sumsub/sns/core/widget/applicantData/SNSApplicantDataBaseFieldView;", "Lcom/sumsub/sns/core/data/listener/SNSCountryPicker$CountryItem;", "country", "", "setCountry", "Lkotlin/Function0;", "", "phoneNumberValidator", "Lkotlin/jvm/functions/Function0;", "getPhoneNumberValidator", "()Lkotlin/jvm/functions/Function0;", "setPhoneNumberValidator", "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function1;", "", "phoneNumberPurifier", "Lkotlin/jvm/functions/Function1;", "getPhoneNumberPurifier", "()Lkotlin/jvm/functions/Function1;", "setPhoneNumberPurifier", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "getPhoneInputLayout", "()Lcom/sumsub/sns/core/widget/SNSFlaggedInputLayout;", "phoneInputLayout", "isValid", "()Z", "getPurePhoneNumber", "()Ljava/lang/String;", "purePhoneNumber", "", "value", "getLabel", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSApplicantDataPhoneFieldView extends SNSApplicantDataBaseFieldView {
    private Function1<? super String, String> phoneNumberPurifier;
    private Function0<Boolean> phoneNumberValidator;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SNSApplicantDataPhoneFieldView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R$attr.sns_applicantDataPhoneFieldLayout : i10, (i12 & 8) != 0 ? R$style.Widget_SNSApplicantDataFieldView_Phone : i11);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.getText();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.CharSequence getLabel() {
        /*
            r1 = this;
            android.widget.TextView r0 = r1.getTvLabel$idensic_mobile_sdk_ui_release()
            if (r0 == 0) goto L_0x000c
            java.lang.CharSequence r0 = r0.getText()
            if (r0 != 0) goto L_0x000e
        L_0x000c:
            java.lang.String r0 = ""
        L_0x000e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView.getLabel():java.lang.CharSequence");
    }

    @NotNull
    public final SNSFlaggedInputLayout getPhoneInputLayout() {
        return (SNSFlaggedInputLayout) getInputLayout();
    }

    public final Function1<String, String> getPhoneNumberPurifier() {
        return this.phoneNumberPurifier;
    }

    public final Function0<Boolean> getPhoneNumberValidator() {
        return this.phoneNumberValidator;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.invoke(getValue());
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String getPurePhoneNumber() {
        /*
            r2 = this;
            kotlin.jvm.functions.Function1<? super java.lang.String, java.lang.String> r0 = r2.phoneNumberPurifier
            if (r0 == 0) goto L_0x0010
            java.lang.String r1 = r2.getValue()
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L_0x0014
        L_0x0010:
            java.lang.String r0 = r2.getValue()
        L_0x0014:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sumsub.sns.core.widget.applicantData.SNSApplicantDataPhoneFieldView.getPurePhoneNumber():java.lang.String");
    }

    public final boolean isValid() {
        Function0<Boolean> function0 = this.phoneNumberValidator;
        return function0 != null ? function0.invoke().booleanValue() : !r.E(getPurePhoneNumber());
    }

    public final void setCountry(@NotNull SNSCountryPicker.CountryItem countryItem) {
        Object tag = getPhoneInputLayout().getTag(Constants.INSTANCE.getTOOLKIT_TAG());
        PhoneNumberKit phoneNumberKit = tag instanceof PhoneNumberKit ? (PhoneNumberKit) tag : null;
        if (phoneNumberKit != null) {
            phoneNumberKit.setCountry(countryItem, true);
        }
    }

    public void setLabel(CharSequence charSequence) {
        TextView tvLabel$idensic_mobile_sdk_ui_release = getTvLabel$idensic_mobile_sdk_ui_release();
        if (tvLabel$idensic_mobile_sdk_ui_release != null) {
            h.a(tvLabel$idensic_mobile_sdk_ui_release, charSequence);
        }
    }

    public final void setPhoneNumberPurifier(Function1<? super String, String> function1) {
        this.phoneNumberPurifier = function1;
    }

    public final void setPhoneNumberValidator(Function0<Boolean> function0) {
        this.phoneNumberValidator = function0;
    }

    public SNSApplicantDataPhoneFieldView(@NotNull Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, 0, 8, (DefaultConstructorMarker) null);
        EditText editText;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SNSApplicantDataPhoneFieldView, i10, i11);
        LayoutInflater.from(context).inflate(obtainStyledAttributes.getResourceId(R$styleable.SNSApplicantDataPhoneFieldView_sns_applicantDataPhoneFieldLayout, R$layout.sns_layout_applicant_data_phone_field), this, true);
        obtainStyledAttributes.recycle();
        EditText editText2 = getEditText();
        if (editText2 != null) {
            editText2.setInputType(3);
        }
        EditText editText3 = getEditText();
        if (editText3 != null) {
            editText3.setFilters(new AnonymousClass2[]{new InputFilter() {
                @NotNull
                public CharSequence filter(@NotNull CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
                    boolean z10;
                    StringBuilder sb2 = new StringBuilder();
                    int length = charSequence.length();
                    for (int i14 = 0; i14 < length; i14++) {
                        char charAt = charSequence.charAt(i14);
                        if (Character.isDigit(charAt) || charAt == '+') {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            sb2.append(charAt);
                        }
                    }
                    return sb2;
                }
            }});
        }
        setInputLayout$idensic_mobile_sdk_ui_release((TextInputLayout) findViewById(R$id.sns_phone));
        TextInputLayout inputLayout = getInputLayout();
        if (!(inputLayout == null || (editText = inputLayout.getEditText()) == null)) {
            editText.addTextChangedListener(new SNSApplicantDataPhoneFieldView$special$$inlined$doAfterTextChanged$1(this));
        }
        onInitializationFinished();
    }
}
