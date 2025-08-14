package com.sumsub.sns.core.widget.autocompletePhone;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0013\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lcom/sumsub/sns/core/widget/autocompletePhone/DetectFormatResult;", "", "", "toString", "", "hashCode", "other", "", "equals", "countryIsoCode", "Ljava/lang/String;", "getCountryIsoCode", "()Ljava/lang/String;", "countryCode", "getCountryCode", "mask", "getMask", "getMaskLength", "()I", "maskLength", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class DetectFormatResult {
    private final String countryCode;
    private final String countryIsoCode;
    @NotNull
    private final String mask;

    public DetectFormatResult(String str, String str2, @NotNull String str3) {
        this.countryIsoCode = str;
        this.countryCode = str2;
        this.mask = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DetectFormatResult)) {
            return false;
        }
        DetectFormatResult detectFormatResult = (DetectFormatResult) obj;
        return Intrinsics.a(this.countryIsoCode, detectFormatResult.countryIsoCode) && Intrinsics.a(this.countryCode, detectFormatResult.countryCode) && Intrinsics.a(this.mask, detectFormatResult.mask);
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getCountryIsoCode() {
        return this.countryIsoCode;
    }

    @NotNull
    public final String getMask() {
        return this.mask;
    }

    public final int getMaskLength() {
        return StringExtensionsKt.getMaskLength(this.mask);
    }

    public int hashCode() {
        String str = this.countryIsoCode;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.countryCode;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode + i10) * 31) + this.mask.hashCode();
    }

    @NotNull
    public String toString() {
        return "DetectFormatResult(countryIsoCode=" + this.countryIsoCode + ", countryCode=" + this.countryCode + ", mask=" + this.mask + ')';
    }
}
