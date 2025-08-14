package com.sumsub.sns.core.presentation.intro;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u0003\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0005\u001a\u00020\u0004HÖ\u0001J\u0013\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\n\u001a\u00020\u0004HÖ\u0001J\u0019\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001a"}, d2 = {"Lcom/sumsub/sns/core/presentation/intro/SNSIntroItem;", "Landroid/os/Parcelable;", "", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "subTitle", "getSubTitle", "iconKey", "getIconKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "idensic-mobile-sdk-ui_release"}, k = 1, mv = {1, 7, 1})
public final class SNSIntroItem implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<SNSIntroItem> CREATOR = new Creator();
    @NotNull
    private final String iconKey;
    @NotNull
    private final String subTitle;
    @NotNull
    private final String title;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<SNSIntroItem> {
        @NotNull
        public final SNSIntroItem createFromParcel(@NotNull Parcel parcel) {
            return new SNSIntroItem(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @NotNull
        public final SNSIntroItem[] newArray(int i10) {
            return new SNSIntroItem[i10];
        }
    }

    public SNSIntroItem(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        this.title = str;
        this.subTitle = str2;
        this.iconKey = str3;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SNSIntroItem)) {
            return false;
        }
        SNSIntroItem sNSIntroItem = (SNSIntroItem) obj;
        return Intrinsics.a(this.title, sNSIntroItem.title) && Intrinsics.a(this.subTitle, sNSIntroItem.subTitle) && Intrinsics.a(this.iconKey, sNSIntroItem.iconKey);
    }

    @NotNull
    public final String getIconKey() {
        return this.iconKey;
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
        return (((this.title.hashCode() * 31) + this.subTitle.hashCode()) * 31) + this.iconKey.hashCode();
    }

    @NotNull
    public String toString() {
        return "SNSIntroItem(title=" + this.title + ", subTitle=" + this.subTitle + ", iconKey=" + this.iconKey + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.iconKey);
    }
}
