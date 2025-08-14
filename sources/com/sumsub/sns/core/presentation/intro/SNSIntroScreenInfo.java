package com.sumsub.sns.core.presentation.intro;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\b\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010\"J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001aR\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0011\u001a\u0004\b \u0010\u0013¨\u0006#"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroScreenInfo;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "subTitle", "getSubTitle", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;", "singleIntro", "Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;", "getSingleIntro", "()Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;", "doIntro", "getDoIntro", "doNotIntro", "getDoNotIntro", "buttonText", "getButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSIntroScreenInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<SNSIntroScreenInfo> CREATOR = new Creator();
    private final String buttonText;
    private final SNSIntroItem doIntro;
    private final SNSIntroItem doNotIntro;
    private final SNSIntroItem singleIntro;
    @NotNull
    private final String subTitle;
    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SNSIntroScreenInfo> {
        @NotNull
        public final SNSIntroScreenInfo createFromParcel(@NotNull Parcel parcel) {
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            SNSIntroItem sNSIntroItem = null;
            SNSIntroItem createFromParcel = parcel.readInt() == 0 ? null : SNSIntroItem.CREATOR.createFromParcel(parcel);
            SNSIntroItem createFromParcel2 = parcel.readInt() == 0 ? null : SNSIntroItem.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                sNSIntroItem = SNSIntroItem.CREATOR.createFromParcel(parcel);
            }
            return new SNSIntroScreenInfo(readString, readString2, createFromParcel, createFromParcel2, sNSIntroItem, parcel.readString());
        }

        @NotNull
        public final SNSIntroScreenInfo[] newArray(int i10) {
            return new SNSIntroScreenInfo[i10];
        }
    }

    public SNSIntroScreenInfo(@NotNull String str, @NotNull String str2, SNSIntroItem sNSIntroItem, SNSIntroItem sNSIntroItem2, SNSIntroItem sNSIntroItem3, String str3) {
        this.title = str;
        this.subTitle = str2;
        this.singleIntro = sNSIntroItem;
        this.doIntro = sNSIntroItem2;
        this.doNotIntro = sNSIntroItem3;
        this.buttonText = str3;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSIntroScreenInfo)) {
            return false;
        }
        SNSIntroScreenInfo sNSIntroScreenInfo = (SNSIntroScreenInfo) obj;
        return Intrinsics.a(this.title, sNSIntroScreenInfo.title) && Intrinsics.a(this.subTitle, sNSIntroScreenInfo.subTitle) && Intrinsics.a(this.singleIntro, sNSIntroScreenInfo.singleIntro) && Intrinsics.a(this.doIntro, sNSIntroScreenInfo.doIntro) && Intrinsics.a(this.doNotIntro, sNSIntroScreenInfo.doNotIntro) && Intrinsics.a(this.buttonText, sNSIntroScreenInfo.buttonText);
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final SNSIntroItem getDoIntro() {
        return this.doIntro;
    }

    public final SNSIntroItem getDoNotIntro() {
        return this.doNotIntro;
    }

    public final SNSIntroItem getSingleIntro() {
        return this.singleIntro;
    }

    @NotNull
    public final String getSubTitle() {
        return this.subTitle;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode = ((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31;
        SNSIntroItem sNSIntroItem = this.singleIntro;
        int i10 = 0;
        int hashCode2 = (hashCode + (sNSIntroItem == null ? 0 : sNSIntroItem.hashCode())) * 31;
        SNSIntroItem sNSIntroItem2 = this.doIntro;
        int hashCode3 = (hashCode2 + (sNSIntroItem2 == null ? 0 : sNSIntroItem2.hashCode())) * 31;
        SNSIntroItem sNSIntroItem3 = this.doNotIntro;
        int hashCode4 = (hashCode3 + (sNSIntroItem3 == null ? 0 : sNSIntroItem3.hashCode())) * 31;
        String str = this.buttonText;
        if (str != null) {
            i10 = str.hashCode();
        }
        return hashCode4 + i10;
    }

    @NotNull
    public String toString() {
        return "SNSIntroScreenInfo(title=" + this.title + ", subTitle=" + this.subTitle + ", singleIntro=" + this.singleIntro + ", doIntro=" + this.doIntro + ", doNotIntro=" + this.doNotIntro + ", buttonText=" + this.buttonText + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        SNSIntroItem sNSIntroItem = this.singleIntro;
        if (sNSIntroItem == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sNSIntroItem.writeToParcel(parcel, i10);
        }
        SNSIntroItem sNSIntroItem2 = this.doIntro;
        if (sNSIntroItem2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sNSIntroItem2.writeToParcel(parcel, i10);
        }
        SNSIntroItem sNSIntroItem3 = this.doNotIntro;
        if (sNSIntroItem3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            sNSIntroItem3.writeToParcel(parcel, i10);
        }
        parcel.writeString(this.buttonText);
    }
}
