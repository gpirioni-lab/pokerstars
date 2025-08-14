package com.sumsub.sns.core.widget.autocompletePhone;

import com.sumsub.sns.core.data.model.remote.c;
import com.sumsub.sns.core.widget.autocompletePhone.util.ExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\f\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0002H\u0002J\u0016\u0010\b\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002R6\u0010\u0012\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fj\u0004\u0018\u0001`\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0018\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006 "}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter;", "", "", "countryCode", "", "", "formattedNumber", "prependCodeAndPlus", "format", "pureNumberString", "prepareFormattedString", "Lcom/sumsub/sns/core/widget/autocompletePhone/DetectFormatResult;", "targetFormat", "string", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$FormatResult;", "", "Lcom/sumsub/sns/core/data/model/remote/c;", "Lcom/sumsub/sns/core/data/model/PhoneCountryCodeWithMasks;", "phoneCountryCodeWithMasks", "Ljava/util/Map;", "getPhoneCountryCodeWithMasks", "()Ljava/util/Map;", "setPhoneCountryCodeWithMasks", "(Ljava/util/Map;)V", "defaultMask", "Lcom/sumsub/sns/core/data/model/remote/c;", "getDefaultMask", "()Lcom/sumsub/sns/core/data/model/remote/c;", "<init>", "()V", "FormatResult", "ResultCode", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class PhoneNumberFormatter {
    @NotNull
    private final c defaultMask = new c("", q.e("###############"));
    private Map<String, c> phoneCountryCodeWithMasks;

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$FormatResult;", "", "", "toString", "", "hashCode", "other", "", "equals", "formattedString", "Ljava/lang/String;", "getFormattedString", "()Ljava/lang/String;", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$ResultCode;", "resultCode", "Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$ResultCode;", "getResultCode", "()Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$ResultCode;", "<init>", "(Ljava/lang/String;Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$ResultCode;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
    public static final class FormatResult {
        @NotNull
        private final String formattedString;
        @NotNull
        private final ResultCode resultCode;

        public FormatResult(@NotNull String str, @NotNull ResultCode resultCode2) {
            this.formattedString = str;
            this.resultCode = resultCode2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FormatResult)) {
                return false;
            }
            FormatResult formatResult = (FormatResult) obj;
            return Intrinsics.a(this.formattedString, formatResult.formattedString) && this.resultCode == formatResult.resultCode;
        }

        @NotNull
        public final String getFormattedString() {
            return this.formattedString;
        }

        public int hashCode() {
            return (this.formattedString.hashCode() * 31) + this.resultCode.hashCode();
        }

        @NotNull
        public String toString() {
            return "FormatResult(formattedString=" + this.formattedString + ", resultCode=" + this.resultCode + ')';
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/PhoneNumberFormatter$ResultCode;", "", "(Ljava/lang/String;I)V", "OK", "CODE_CHANGED", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum ResultCode {
        OK,
        CODE_CHANGED
    }

    private final List<Character> prepareFormattedString(String str, String str2) {
        List<Character> F1 = u.F1(str2);
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (F1.size() > i10) {
                if (str.charAt(i10) == ' ' && F1.get(i10).charValue() != ' ') {
                    F1.add(i10, ' ');
                } else if (str.charAt(i10) == '-' && F1.get(i10).charValue() != '-') {
                    F1.add(i10, '-');
                } else if (str.charAt(i10) == '(' && F1.get(i10).charValue() != '(') {
                    F1.add(i10, '(');
                } else if (str.charAt(i10) == ')' && F1.get(i10).charValue() != ')') {
                    F1.add(i10, ')');
                } else if (str.charAt(i10) == '+' && F1.get(i10).charValue() != '+') {
                    F1.add(i10, '+');
                }
            }
        }
        return F1;
    }

    private final List<Character> prependCodeAndPlus(String str, List<Character> list) {
        boolean isEmpty = list.isEmpty();
        List<Character> V0 = z.V0(list);
        boolean z10 = false;
        V0.add(0, '+');
        if (str != null) {
            if (str.length() > 0) {
                z10 = true;
            }
            if (!z10) {
                str = null;
            }
            if (str != null) {
                V0.addAll(1, u.E1(str));
                if (!isEmpty) {
                    V0.add(str.length() + 1, ' ');
                }
            }
        }
        return V0;
    }

    @NotNull
    public final FormatResult format(@NotNull DetectFormatResult detectFormatResult, @NotNull String str) {
        return new FormatResult(ExtensionsKt.toRawString(prependCodeAndPlus(detectFormatResult.getCountryCode(), prepareFormattedString(detectFormatResult.getMask(), c.Companion.a(detectFormatResult.getCountryCode(), str)))), ResultCode.OK);
    }

    @NotNull
    public final c getDefaultMask() {
        return this.defaultMask;
    }

    public final void setPhoneCountryCodeWithMasks(Map<String, c> map) {
        this.phoneCountryCodeWithMasks = map;
    }
}
